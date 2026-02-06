package it.etg.pmpm.game.examen.dao

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = (arrayOf(ArcadeEntity::class)), version = 1)
abstract class ArcadeDatabase: RoomDatabase() {
    abstract fun ArcadeDao(): ArcadeDao
}