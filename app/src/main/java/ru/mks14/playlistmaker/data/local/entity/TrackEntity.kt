package ru.mks14.playlistmaker.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tracks")
data class TrackEntity(
    @PrimaryKey val id: Long,
    @ColumnInfo(name = "track_name") val trackName: String,
    @ColumnInfo(name = "artist_name") val artistName: String,
    @ColumnInfo(name = "track_time") val trackTime: String,
    val image: String?,
    @ColumnInfo(name = "high_image") val highImage: String?,
    val favorite: Boolean
)
