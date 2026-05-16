package com.sante.priceindex.viewmodel;

import com.sante.priceindex.repository.ReportRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class CalculatorViewModel_Factory implements Factory<CalculatorViewModel> {
  private final Provider<ReportRepository> reportRepositoryProvider;

  public CalculatorViewModel_Factory(Provider<ReportRepository> reportRepositoryProvider) {
    this.reportRepositoryProvider = reportRepositoryProvider;
  }

  @Override
  public CalculatorViewModel get() {
    return newInstance(reportRepositoryProvider.get());
  }

  public static CalculatorViewModel_Factory create(
      Provider<ReportRepository> reportRepositoryProvider) {
    return new CalculatorViewModel_Factory(reportRepositoryProvider);
  }

  public static CalculatorViewModel newInstance(ReportRepository reportRepository) {
    return new CalculatorViewModel(reportRepository);
  }
}
