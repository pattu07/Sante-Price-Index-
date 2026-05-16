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
public final class ReportsViewModel_Factory implements Factory<ReportsViewModel> {
  private final Provider<ReportRepository> repositoryProvider;

  public ReportsViewModel_Factory(Provider<ReportRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ReportsViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static ReportsViewModel_Factory create(Provider<ReportRepository> repositoryProvider) {
    return new ReportsViewModel_Factory(repositoryProvider);
  }

  public static ReportsViewModel newInstance(ReportRepository repository) {
    return new ReportsViewModel(repository);
  }
}
