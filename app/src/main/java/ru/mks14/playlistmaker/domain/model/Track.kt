package ru.mks14.playlistmaker.domain.model


data class Track(
    val id: Long,
    val trackName: String,
    val artistName: String,
    val trackTime: String,
    val image: String?,
    val highImage: String?,
    var favorite: Boolean
)
