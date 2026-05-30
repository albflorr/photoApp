package com.example.photoapp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [PhotoEntity::class], version = 1, exportSchema = false)
abstract class PhotoDatabase: RoomDatabase() {

  abstract fun photoDao(): PhotoDao

  companion object{
    @Volatile
    private var INSTANCE: PhotoDatabase? = null

    fun getInstance(context: Context): PhotoDatabase{
     return INSTANCE?: synchronized(this){
       val instance = Room.databaseBuilder(
         context.applicationContext,
         klass = PhotoDatabase::class.java,
         name = "photo_database"
       ).build()
       INSTANCE = instance
       instance
     }
    }
  }
}