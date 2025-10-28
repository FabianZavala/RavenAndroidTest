package com.example.ravenandroidtest.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DeletedArticleDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(deleted: DeletedArticleEntity)

    @Query("SELECT id FROM deleted_articles")
    fun getDeletedIds(): Flow<List<String>>

    @Query("SELECT id FROM deleted_articles")
    suspend fun getDeletedIdsOnce(): List<String>
}