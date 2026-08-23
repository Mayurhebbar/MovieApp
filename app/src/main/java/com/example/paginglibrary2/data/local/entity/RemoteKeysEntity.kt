package com.example.paginglibrary2.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "remote_keys")
data class RemoteKeysEntity(
    @PrimaryKey
    val imdbID: String,
    val prevKey: Int?,
    val nextKey : Int?
)
