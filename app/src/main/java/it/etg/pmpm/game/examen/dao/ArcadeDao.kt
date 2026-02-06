package it.etg.pmpm.game.examen.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface ArcadeDao {
    @Query("SELECT * FROM gameworld ")
    suspend fun getAll(): List<ArcadeEntity>
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun Insert(gameworld: ArcadeEntity)
}