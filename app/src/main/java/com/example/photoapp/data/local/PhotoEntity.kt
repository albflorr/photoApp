package com.example.photoapp.data.local

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.photoapp.domain.model.Photo
import com.example.photoapp.domain.model.Source
@Entity(tableName = "photos")
data class PhotoEntity(
  @PrimaryKey val id:Int,
  val width:Int,
  val height:Int,
  val url:String,
  val photographer:String,
  @Embedded val src: SourceEntity
)

fun PhotoEntity.toDomainModel(): Photo = Photo(
  id= id,width=width,height = height,url=url,photographer=photographer,src=src.toDomainModel()
)
fun SourceEntity.toDomainModel(): Source = Source(
  original = original,large2x = large2x,large=large,medium=medium,small= small,portrait=portrait,
  landscape = landscape,tiny=tiny
)
fun Photo.toEntity(): PhotoEntity = PhotoEntity(
  id= id,width=width,height = height,url=url,photographer=photographer,src=src.toEntity()
)
fun Source.toEntity(): SourceEntity = SourceEntity(
  original = original,large2x = large2x,large=large,medium=medium,small= small,portrait=portrait,
  landscape = landscape,tiny=tiny
)