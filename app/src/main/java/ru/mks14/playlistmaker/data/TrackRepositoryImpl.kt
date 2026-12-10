package ru.mks14.playlistmaker.data

import androidx.room.RoomDatabase
import androidx.room.withTransaction
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import ru.mks14.playlistmaker.data.local.dao.PlaylistDao
import ru.mks14.playlistmaker.data.local.dao.TrackDao
import ru.mks14.playlistmaker.data.local.entity.PlaylistSongCrossRef
import ru.mks14.playlistmaker.data.local.entity.toDomain
import ru.mks14.playlistmaker.data.local.entity.toEntity
import ru.mks14.playlistmaker.data.network.NetworkClient
import ru.mks14.playlistmaker.data.network.dto.TrackRequest
import ru.mks14.playlistmaker.data.network.dto.TracksSearchRequest
import ru.mks14.playlistmaker.data.network.dto.toDomain
import ru.mks14.playlistmaker.domain.api.TrackRepository
import ru.mks14.playlistmaker.domain.model.Track


class TrackRepositoryImpl(
    private val db: RoomDatabase,
    private val trackDao: TrackDao,
    private val playlistDao: PlaylistDao,
    private val networkClient: NetworkClient
) : TrackRepository {

    override suspend fun searchTracks(expression: String): List<Track> {
        val tracks = networkClient.searchTracks(TracksSearchRequest(expression)).results.map {
            it.toDomain()
        }
        return tracks
    }

    override suspend fun deleteTrack(track: Track) {
        trackDao.deleteTrack(track.toEntity())
    }

    override suspend fun deleteTrackFromPlaylist(trackId: Long, playlistId: Long) {
        val ref = playlistDao.getPlaylistTrackRef(playlistId = playlistId, trackId = trackId) ?: return
        playlistDao.deletePlaylistTrackRef(ref)

        val count = playlistDao.countTrackRef(trackId)
        if (count <= 0) {
            val track = trackDao.getTrack(trackId) ?: return
            if (!track.favorite) {
                trackDao.deleteTrack(track)
            }
        }
    }

    override fun getFavoriteTrack(): Flow<List<Track>> = trackDao.getFavoriteTrack().map {
        it.map { track ->
            track.toDomain()
        }
    }

    override fun getTrackById(id: Long): Flow<Track?> = flow {
        val localTrack = trackDao.getTrack(id)?.toDomain()
        if (localTrack != null) {
            emit(localTrack)
        } else {
            try {
                val response = networkClient.lookUp(TrackRequest(id))
                val remoteTrack = response.results.firstOrNull()?.toDomain()
                if (remoteTrack != null) {
                    trackDao.insert(remoteTrack.toEntity())
                    emit(remoteTrack)
                } else {
                    emit(null)
                }
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                emit(null)
            }
        }
    }


    override suspend fun updateTrackFavoriteStatus(track: Track, isFavorite: Boolean) {
        trackDao.update(track.copy(favorite = isFavorite).toEntity())
    }

    override suspend fun insertTrackToPlaylist(track: Track, playlistId: Long) {
        db.withTransaction {
            trackDao.insert(track.toEntity())
            playlistDao.insertTrackIntoPlaylist(
                PlaylistSongCrossRef(playlistId = playlistId, trackId = track.id)
            )
        }
    }

}
