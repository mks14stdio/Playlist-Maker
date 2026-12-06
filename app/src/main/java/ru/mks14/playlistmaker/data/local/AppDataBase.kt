package ru.mks14.playlistmaker.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import ru.mks14.playlistmaker.data.local.dao.PlaylistDao
import ru.mks14.playlistmaker.data.local.dao.TrackDao
import ru.mks14.playlistmaker.data.local.entity.PlaylistEntity
import ru.mks14.playlistmaker.data.local.entity.PlaylistSongCrossRef
import ru.mks14.playlistmaker.data.local.entity.TrackEntity

@Database(version = 1, entities = [PlaylistEntity::class, TrackEntity::class, PlaylistSongCrossRef::class])
abstract class AppDataBase : RoomDatabase() {
    abstract fun trackDao() : TrackDao
    abstract fun playlistDao() : PlaylistDao
}