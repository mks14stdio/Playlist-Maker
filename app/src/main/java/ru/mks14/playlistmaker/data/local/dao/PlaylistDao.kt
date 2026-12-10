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
import ru.mks14.playlistmaker.data.local.entity.PlaylistWithSong

@Dao
interface PlaylistDao {


    @Transaction
    @Query("SELECT * FROM playlists WHERE id = :id;")
    fun getPlaylistWithTracks(id: Long) : Flow<PlaylistWithSong?>

    @Transaction
    @Query("SELECT * FROM playlists;")
    fun getPlaylistsWithTracks() : Flow<List<PlaylistWithSong>>

    @Query("DELETE FROM playlists WHERE id = :id;")
    suspend fun deleteById(id: Long)

    @Delete
    suspend fun deletePlaylistTrackRef(playlistSongCrossRef: PlaylistSongCrossRef)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertTrackIntoPlaylist(playlistSongCrossRef: PlaylistSongCrossRef)

    @Query("SELECT * FROM playlist_track_cross_ref WHERE playlist_id = :playlistId AND track_id = :trackId")
    suspend fun getPlaylistTrackRef(playlistId: Long, trackId: Long) : PlaylistSongCrossRef?

    @Query("SELECT COUNT(*) FROM playlist_track_cross_ref WHERE track_id = :trackId")
    suspend fun countTrackRef(trackId: Long) : Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(playlistEntity: PlaylistEntity)
}