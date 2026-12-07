package ru.mks14.playlistmaker.data.network

import retrofit2.http.GET
import retrofit2.http.Query
import ru.mks14.playlistmaker.data.network.dto.TracksSearchResponse

interface ITunesApi {
    @GET("/search")
    suspend fun searchTracks(
        @Query("term") term: String,
        @Query("entity") entity: String = "song",
        @Query("limit") limit: Int = 25
    ): TracksSearchResponse

    @GET("/lookup")
    suspend fun lookup(
        @Query("id") id: Long,
        @Query("entity") entity: String = "song"
    ): TracksSearchResponse
}
