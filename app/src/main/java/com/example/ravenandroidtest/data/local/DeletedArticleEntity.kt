package com.example.ravenandroidtest.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "deleted_articles")
data class DeletedArticleEntity(
    @PrimaryKey val id: String
)