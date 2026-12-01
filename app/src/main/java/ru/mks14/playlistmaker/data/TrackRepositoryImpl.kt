package ru.mks14.playlistmaker.data

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import ru.mks14.playlistmaker.data.dto.TrackRequest
import ru.mks14.playlistmaker.data.dto.TracksSearchRequest
import ru.mks14.playlistmaker.data.dto.toDomain
import ru.mks14.playlistmaker.data.network.NetworkClient
import ru.mks14.playlistmaker.domain.api.TrackRepository
import ru.mks14.playlistmaker.domain.model.Track


class TrackRepositoryImpl(
    private val database: DatabaseMock,
    private val networkClient: NetworkClient
) : TrackRepository {

    override suspend fun searchTracks(expression: String): List<Track> {
        val tracks = networkClient.searchTracks(TracksSearchRequest(expression)).results.map {
            it.toDomain()
        }
        return tracks
    }

    override fun getTrackById(id: Long): Flow<Track?> = flow {
        val localTrack = database.findTrackById(id)
        if (localTrack != null) {
            emit(localTrack)
        } else {
            try {
                val response = networkClient.lookUp(TrackRequest(id))
                val remoteTrack = response.results.firstOrNull()?.toDomain()
                if (remoteTrack != null) {
                    database.insertTrack(remoteTrack)
                    emit(remoteTrack)
                } else {
                    emit(null)
                }
            } catch (e: CancellationException) { throw e } catch (e: Exception) {
                emit(null)
            }
        }
    }


    override fun getTrackByNameAndArtist(track: Track): Flow<Track?> {
        return database.getTrackByNameAndArtist(track)
    }

    override suspend fun updateTrackFavoriteStatus(track: Track, isFavorite: Boolean) {
        database.updateTrack(track.copy(favorite = isFavorite))
    }

    override fun getFavoriteTracks(): Flow<List<Track>> {
        return database.getFavoriteTracks()
    }

    override suspend fun insertTrackToPlaylist(
        track: Track,
        playlistId: Long
    ) {
        database.insertTrack(track)
        database.addTrackToPlaylist(track.id, playlistId)
    }

    override suspend fun deleteTrackFromPlaylist(track: Track, playlistId: Long) {
        database.removeTrackFromPlaylist(track.id, playlistId)
    }
}
