package ru.mks14.playlistmaker.data.dto

data class TrackDTO(
    val id: Long,
    val trackName: String,
    val artistName: String,
    val trackTimeMillis: Long,
    val image: String,
    val favorite: Boolean
)
