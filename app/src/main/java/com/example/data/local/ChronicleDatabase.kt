package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        LessonProgressEntity::class,
        UserStatsEntity::class,
        BookmarkedSourceEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class ChronicleDatabase : RoomDatabase() {
    abstract fun chronicleDao(): ChronicleDao

    companion object {
        @Volatile
        private var INSTANCE: ChronicleDatabase? = null

        fun getInstance(context: Context): ChronicleDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    ChronicleDatabase::class.java,
                    "chronicle_world_history.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
