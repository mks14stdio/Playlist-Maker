package ru.mks14.playlistmaker.data.network

import ru.mks14.playlistmaker.data.dto.BaseResponse
import ru.mks14.playlistmaker.data.dto.TrackRequest
import ru.mks14.playlistmaker.data.dto.TracksSearchRequest
import ru.mks14.playlistmaker.data.dto.TracksSearchResponse

interface NetworkClient {
    suspend fun searchTracks(dto: TracksSearchRequest) : TracksSearchResponse
    suspend fun lookUp(dto: TrackRequest) : TracksSearchResponse

}