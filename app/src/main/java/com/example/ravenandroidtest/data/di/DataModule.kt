package com.example.ravenandroidtest.data.di

import android.content.Context
import androidx.room.Room
import com.example.ravenandroidtest.data.local.AppDatabase
import com.example.ravenandroidtest.data.local.DeletedArticleDao
import com.example.ravenandroidtest.data.local.NewsArticleDao
import com.example.ravenandroidtest.data.remote.ApiService
import com.example.ravenandroidtest.data.repository.ArticlesRepositoryImpl
import com.example.ravenandroidtest.domain.repository.ArticlesRepository
import com.squareup.moshi.Moshi
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.hilt.android.qualifiers.ApplicationContext
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataBindsModule {
    @Binds
    abstract fun bindNewsRepository(impl: ArticlesRepositoryImpl): ArticlesRepository
}

@Module
@InstallIn(SingletonComponent::class)
object DataProvidesModule {

    @Provides
    @Singleton
    fun provideMoshi(): Moshi = Moshi.Builder().build()

    @Provides
    @Singleton
    fun provideOkHttp(): OkHttpClient {
        val logger = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        return OkHttpClient.Builder()
            .addInterceptor(logger)
            .build()
    }

    @Provides
    @Singleton
    fun provideHnApiService(okHttp: OkHttpClient, moshi: Moshi): ApiService {
        return Retrofit.Builder()
            .baseUrl("https://hn.algolia.com/")
            .client(okHttp)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(ApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext ctx: Context): AppDatabase =
        Room.databaseBuilder(ctx, AppDatabase::class.java, "articles_db").build()

    @Provides
    fun provideNewsDao(db: AppDatabase): NewsArticleDao = db.newsArticleDao()

    @Provides
    fun provideDeletedDao(db: AppDatabase): DeletedArticleDao = db.deletedArticleDao()
}