package ru.mks14.playlistmaker.data.network

import ru.mks14.playlistmaker.data.dto.BaseResponse

interface NetworkClient {
    fun doRequest(dto: Any) : BaseResponse
}