package ru.mks14.playlistmaker.domain.api

import ru.mks14.playlistmaker.domain.model.Track


interface TrackRepository {
    suspend fun searchTracks(expression: String): List<Track>
}