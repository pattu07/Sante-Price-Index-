package com.sante.priceindex.di;

import com.sante.priceindex.room.MandiPriceDao;
import com.sante.priceindex.room.SanteDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class AppModule_ProvideMandiPriceDaoFactory implements Factory<MandiPriceDao> {
  private final Provider<SanteDatabase> databaseProvider;

  public AppModule_ProvideMandiPriceDaoFactory(Provider<SanteDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public MandiPriceDao get() {
    return provideMandiPriceDao(databaseProvider.get());
  }

  public static AppModule_ProvideMandiPriceDaoFactory create(
      Provider<SanteDatabase> databaseProvider) {
    return new AppModule_ProvideMandiPriceDaoFactory(databaseProvider);
  }

  public static MandiPriceDao provideMandiPriceDao(SanteDatabase database) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideMandiPriceDao(database));
  }
}
