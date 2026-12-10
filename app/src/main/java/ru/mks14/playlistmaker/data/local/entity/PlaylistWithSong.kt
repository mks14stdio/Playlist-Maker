package ru.mks14.playlistmaker.data.local.entity

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import ru.mks14.playlistmaker.domain.model.Playlist

data class PlaylistWithSong(
    @Embedded val playlist: PlaylistEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(PlaylistSongCrossRef::class,
            parentColumn = "playlist_id", entityColumn = "track_id")
    ) val tracks: List<TrackEntity>
)


fun PlaylistWithSong.toPlaylistDomain(): Playlist = Playlist(
    id = this.playlist.id,
    name = this.playlist.name,
    description = this.playlist.description,
    coverImageUri = this.playlist.coverImageUri,
    tracks = tracks.map { it.toDomain() }
)