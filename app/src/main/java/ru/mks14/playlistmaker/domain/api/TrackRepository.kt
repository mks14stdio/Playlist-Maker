package ru.mks14.playlistmaker.domain.api

import kotlinx.coroutines.flow.Flow
import ru.mks14.playlistmaker.domain.model.Playlist
import ru.mks14.playlistmaker.domain.model.Track


interface TrackRepository {
    suspend fun searchTracks(expression: String): List<Track>


    suspend fun deleteTrack(track: Track)
    suspend fun deleteTrackFromPlaylist(trackId: Long, playlistId: Long)

    fun getFavoriteTrack(): Flow<List<Track>>
    fun getTrackById(id: Long): Flow<Track?>

    suspend fun insertTrackToPlaylist(track: Track, playlistId: Long)

    suspend fun updateTrackFavoriteStatus(track: Track, isFavorite: Boolean)
}