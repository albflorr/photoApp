package com.example.photoapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PhotoDao {
  @Query("SELECT * FROM photos ORDER BY id ASC")
  fun getAllPhotos(): Flow<List<PhotoEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertAll(photos: List<PhotoEntity>)

  @Query("DELETE FROM photos")
  suspend fun deleteAll()
}