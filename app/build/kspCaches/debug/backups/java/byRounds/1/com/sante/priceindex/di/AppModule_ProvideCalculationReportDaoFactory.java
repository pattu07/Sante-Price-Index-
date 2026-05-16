package com.sante.priceindex.di;

import com.sante.priceindex.room.CalculationReportDao;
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
public final class AppModule_ProvideCalculationReportDaoFactory implements Factory<CalculationReportDao> {
  private final Provider<SanteDatabase> databaseProvider;

  public AppModule_ProvideCalculationReportDaoFactory(Provider<SanteDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public CalculationReportDao get() {
    return provideCalculationReportDao(databaseProvider.get());
  }

  public static AppModule_ProvideCalculationReportDaoFactory create(
      Provider<SanteDatabase> databaseProvider) {
    return new AppModule_ProvideCalculationReportDaoFactory(databaseProvider);
  }

  public static CalculationReportDao provideCalculationReportDao(SanteDatabase database) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideCalculationReportDao(database));
  }
}
