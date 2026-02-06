package it.etg.pmpm.game.examen.dao

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "gameworld")
data class ArcadeEntity(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    var title: String = "",
    var genre: String = ""
)
