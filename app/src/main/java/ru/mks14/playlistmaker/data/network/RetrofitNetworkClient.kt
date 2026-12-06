package ru.mks14.playlistmaker.data.network

import ru.mks14.playlistmaker.data.network.dto.TrackRequest
import ru.mks14.playlistmaker.data.network.dto.TracksSearchRequest
import ru.mks14.playlistmaker.data.network.dto.TracksSearchResponse

class RetrofitNetworkClient(private val api: ITunesApi) : NetworkClient {

    override suspend fun searchTracks(dto: TracksSearchRequest): TracksSearchResponse {
        val term = dto.expression.replace(Regex(" "), "+")
        return api.searchTracks(term = term)
    }

    override suspend fun lookUp(dto: TrackRequest): TracksSearchResponse = api.lookup(id = dto.trackId)

}