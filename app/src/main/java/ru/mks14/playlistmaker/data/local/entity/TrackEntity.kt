package ru.mks14.playlistmaker.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import ru.mks14.playlistmaker.domain.model.Track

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


fun TrackEntity.toDomain(): Track = Track(
    id = this.id,
    trackName = this.trackName,
    artistName = this.artistName,
    trackTime = this.trackTime,
    image = this.image,
    highImage = this.highImage,
    favorite = this.favorite
)

fun Track.toEntity(): TrackEntity = TrackEntity(
    id = this.id,
    trackName = this.trackName,
    artistName = this.artistName,
    trackTime = this.trackTime,
    image = this.image,
    highImage = this.highImage,
    favorite = this.favorite
)