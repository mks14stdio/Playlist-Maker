package ru.mks14.playlistmaker.data.network.dto

import ru.mks14.playlistmaker.domain.model.Track
import java.util.Locale

data class TrackDTO(
    val trackId: Long,
    val trackName: String,
    val artistName: String,
    val trackTimeMillis: Long,
    val artworkUrl100: String?,
)

fun TrackDTO.toDomain() = Track(
    id = trackId,
    trackName = trackName,
    artistName = artistName,
    trackTime = trackTimeMillis.toTime(),
    image = artworkUrl100,
    highImage = artworkUrl100.toHigh(),
    favorite = false,
)

private fun String?.toHigh(): String? {
    return this?.replace(Regex("/[^/]+$"), "/1000x1000bb.jpg")
}

private fun Long.toTime(): String {
    val minutes = (this / 1000) / 60
    val seconds = (this / 1000) % 60
    return String.format(Locale.US, "%02d:%02d", minutes, seconds)
}