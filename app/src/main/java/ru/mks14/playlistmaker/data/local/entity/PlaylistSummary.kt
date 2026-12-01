package ru.mks14.playlistmaker.data.local.entity

import androidx.room.ColumnInfo

data class PlaylistSummary(
    val id: Long,
    val name: String,
    val description: String,
    @ColumnInfo(name = "cover_image_uri") val coverImageUri: String?,
    @ColumnInfo(name = "tracks_count") val tracksCount: Int
)
