package com.elam.weatherintelligence.di

import android.content.Context
import androidx.room.Room
import com.elam.weatherintelligence.core.database.WeatherDatabase
import com.elam.weatherintelligence.data.local.dao.HourlyWeatherDao
import com.elam.weatherintelligence.data.local.dao.DailyWeatherDao
import com.elam.weatherintelligence.data.local.dao.WeatherDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import kotlin.jvm.java

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): WeatherDatabase {

        return Room.databaseBuilder(
            context,
            WeatherDatabase::class.java,
            "weather.db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideWeatherDao(
        database: WeatherDatabase
    ): WeatherDao {

        return database.weatherDao()
    }

    @Provides
    @Singleton
    fun provideHourlyWeatherDao(
        database: WeatherDatabase
    ): HourlyWeatherDao = database.hourlyWeatherDao()

    @Provides
    fun provideDailyWeatherDao(
        database: WeatherDatabase
    ): DailyWeatherDao = database.dailyWeatherDao()
}