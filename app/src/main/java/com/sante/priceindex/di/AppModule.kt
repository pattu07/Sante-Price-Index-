package com.sante.priceindex.di

import android.content.Context
import androidx.room.Room
import com.sante.priceindex.room.CalculationReportDao
import com.sante.priceindex.room.MandiPriceDao
import com.sante.priceindex.room.SanteDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): SanteDatabase =
        Room.databaseBuilder(context, SanteDatabase::class.java, "sante_price_index.db").build()

    @Provides
    fun provideMandiPriceDao(database: SanteDatabase): MandiPriceDao = database.mandiPriceDao()

    @Provides
    fun provideCalculationReportDao(database: SanteDatabase): CalculationReportDao =
        database.calculationReportDao()
}
