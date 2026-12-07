package ru.mks14.playlistmaker.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.mks14.playlistmaker.data.local.dao.PlaylistDao
import ru.mks14.playlistmaker.data.local.entity.PlaylistEntity
import ru.mks14.playlistmaker.data.local.entity.toPlaylistDomain
import ru.mks14.playlistmaker.domain.api.PlaylistsRepository
import ru.mks14.playlistmaker.domain.model.Playlist

class PlaylistsRepositoryImpl(
    private val playlistDao: PlaylistDao
) : PlaylistsRepository {

    override fun getPlaylist(playlistId: Long): Flow<Playlist?> {
        return playlistDao.getPlaylistWithTracks(playlistId).map { it?.toPlaylistDomain() }
    }

    override fun getAllPlaylists(): Flow<List<Playlist>> {
        return playlistDao.getPlaylistsWithTracks().map { it.map { it.toPlaylistDomain() } }
    }

    override suspend fun addNewPlaylist(name: String, description: String, coverImageUri: String?) {
        playlistDao.insert(
            PlaylistEntity(
                id = 0,
                name = name,
                description = description,
                coverImageUri = coverImageUri
            )
        )
    }

    override suspend fun deletePlaylistById(id: Long) {
        playlistDao.deleteById(id)
    }
}