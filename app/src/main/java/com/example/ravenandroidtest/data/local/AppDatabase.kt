package com.example.ravenandroidtest.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [NewsArticleEntity::class, DeletedArticleEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun newsArticleDao(): NewsArticleDao
    abstract fun deletedArticleDao(): DeletedArticleDao
}