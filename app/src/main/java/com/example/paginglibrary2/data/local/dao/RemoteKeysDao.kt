package com.example.paginglibrary2.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import com.example.paginglibrary2.data.local.entity.RemoteKeysEntity

@Dao
interface RemoteKeysDao {
    @Insert(onConflict = REPLACE)
    suspend fun addRemoteKeys(searchList: List<RemoteKeysEntity>)

    @Query("DELETE FROM remote_keys")
    suspend fun deleteRemoteKeys()

    @Query("SELECT * FROM remote_keys WHERE imdbID = :imdbID")
    suspend fun getRemoteKeys(imdbID : String) : RemoteKeysEntity
}