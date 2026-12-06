package ru.mks14.playlistmaker.data.network

import ru.mks14.playlistmaker.data.network.dto.TrackRequest
import ru.mks14.playlistmaker.data.network.dto.TracksSearchRequest
import ru.mks14.playlistmaker.data.network.dto.TracksSearchResponse

interface NetworkClient {
    suspend fun searchTracks(dto: TracksSearchRequest) : TracksSearchResponse
    suspend fun lookUp(dto: TrackRequest) : TracksSearchResponse

}