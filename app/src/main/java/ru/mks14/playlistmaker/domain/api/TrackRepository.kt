package ru.mks14.playlistmaker.domain.api

import kotlinx.coroutines.flow.Flow
import ru.mks14.playlistmaker.domain.model.Track


interface TrackRepository {
    suspend fun searchTracks(expression: String): List<Track>

    fun getTrackById(id: Long): Flow<Track?>

    fun getTrackByNameAndArtist(track: Track): Flow<Track?>

    fun getFavoriteTracks(): Flow<List<Track>>

    suspend fun insertTrackToPlaylist(track: Track, playlistId: Long)

    suspend fun deleteTrackFromPlaylist(track: Track, playlistId: Long)

    suspend fun updateTrackFavoriteStatus(track: Track, isFavorite: Boolean)
}