package com.warrior.crosspost.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [VideoRecord::class], version = 1, exportSchema = true)
abstract class WarriorDatabase : RoomDatabase() {
    abstract fun videoDao(): VideoDao

    companion object {
        @Volatile private var INSTANCE: WarriorDatabase? = null
        fun get(context: Context): WarriorDatabase = INSTANCE ?: synchronized(this) {
            INSTANCE ?: Room.databaseBuilder(
                context.applicationContext,
                WarriorDatabase::class.java,
                "crosspost-warrior.db"
            ).build().also { INSTANCE = it }
        }
    }
}
