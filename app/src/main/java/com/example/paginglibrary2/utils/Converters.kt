package com.example.paginglibrary2.utils

import androidx.room.TypeConverter
import com.example.paginglibrary2.data.local.entity.RatingEntity
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Converters {

    val gson : Gson = Gson()

    @TypeConverter
    fun fromRatingList(ratingEntity : List<RatingEntity>) : String?{
        if(ratingEntity.isEmpty()) return null
        val type = object : TypeToken<List<RatingEntity>>() {}.type
        return gson.toJson(ratingEntity,type)
    }

    @TypeConverter
    fun toRatingList(ratingString : String) : List<RatingEntity>?{
        if(ratingString.isEmpty()) return null
        val type = object : TypeToken<List<RatingEntity>>() {}.type
        return gson.fromJson(ratingString,type)
    }
}