package ru.mks14.playlistmaker.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow
import ru.mks14.playlistmaker.data.local.entity.PlaylistEntity
import ru.mks14.playlistmaker.data.local.entity.PlaylistSongCrossRef
import ru.mks14.playlistmaker.data.local.entity.PlaylistSummary
import ru.mks14.playlistmaker.data.local.entity.PlaylistWithSong

@Dao
interface PlaylistDao {

    @Transaction
    @Query("""
        SELECT 
            p.id AS id,
            p.name AS name,
            p.description AS description,
            p.cover_image_uri AS cover_image_uri,
            COUNT(ref.track_id) AS tracks_count
        FROM playlists AS p
        LEFT JOIN playlist_track_cross_ref ref ON p.id == ref.playlist_id
        GROUP BY p.id
    """)
    fun getPlaylistSummaries(id: Long) : Flow<PlaylistSummary>

    @Delete
    suspend fun removeTrackRef(playlistSongCrossRef: PlaylistSongCrossRef)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(playlistEntity: PlaylistEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertTrackIntoPlaylist(playlistSongCrossRef: PlaylistSongCrossRef)
}