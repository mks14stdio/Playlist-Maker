package ru.mks14.playlistmaker.domain.api

import ru.mks14.playlistmaker.domain.model.Track

interface TrackSearchInteractor {
    suspend fun searchTracks(expression: String): List<Track>
}