package ru.mks14.playlistmaker.domain.impl

import ru.mks14.playlistmaker.domain.api.TrackRepository
import ru.mks14.playlistmaker.domain.api.TrackSearchInteractor
import ru.mks14.playlistmaker.domain.model.Track

class TrackSearchInteractorImpl
    (private val trackRepository: TrackRepository)
    : TrackSearchInteractor {
    override suspend fun searchTracks(expression: String): List<Track> {
        return trackRepository.searchTracks(expression)
    }
}