package com.example.ravenandroidtest.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NewsArticleDao {
    @Query("SELECT * FROM news_articles ORDER BY createdAt DESC")
    fun getAll(): Flow<List<NewsArticleEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<NewsArticleEntity>)

    @Query("DELETE FROM news_articles WHERE id = :id")
    suspend fun deleteById(id: String)
}