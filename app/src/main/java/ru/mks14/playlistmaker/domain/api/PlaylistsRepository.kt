package ru.mks14.playlistmaker.domain.api

import kotlinx.coroutines.flow.Flow
import ru.mks14.playlistmaker.domain.model.Playlist
import ru.mks14.playlistmaker.domain.model.Track

interface PlaylistsRepository {
    fun getPlaylist(playlistId: Long): Flow<Playlist?>
    fun getAllPlaylists(): Flow<List<Playlist>>


    suspend fun addNewPlaylist(name: String, description: String, coverImageUri: String?)
}