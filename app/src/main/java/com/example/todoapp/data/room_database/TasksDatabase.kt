package com.example.todoapp.data.room_database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
@Database(entities = [TaskItem::class], version = 1)
abstract class TasksDatabase: RoomDatabase() {
    abstract fun taskDao(): TaskDao
    companion object {
        @Volatile
        private var INSTANCE: TasksDatabase?=null
        fun getDatabase(context: Context): TasksDatabase{
            return INSTANCE ?:synchronized(this){
                Room.databaseBuilder(
                    context.applicationContext,
                    TasksDatabase::class.java,
                    "tasks_database"
                ).fallbackToDestructiveMigration().build().also{INSTANCE =it}
            }
        }
    }
}