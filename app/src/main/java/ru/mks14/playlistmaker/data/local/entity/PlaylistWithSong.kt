package ru.mks14.playlistmaker.data.local.entity

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation

data class PlaylistWithSong(
    @Embedded val playlist: PlaylistEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(PlaylistSongCrossRef::class,
            parentColumn = "playlist_id", entityColumn = "track_id")
    ) val tracks: List<TrackEntity>
)