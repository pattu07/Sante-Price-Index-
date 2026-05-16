package com.sante.priceindex.viewmodel;

import com.sante.priceindex.repository.MandiRepository;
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
public final class MandiPricesViewModel_Factory implements Factory<MandiPricesViewModel> {
  private final Provider<MandiRepository> repositoryProvider;

  public MandiPricesViewModel_Factory(Provider<MandiRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public MandiPricesViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static MandiPricesViewModel_Factory create(Provider<MandiRepository> repositoryProvider) {
    return new MandiPricesViewModel_Factory(repositoryProvider);
  }

  public static MandiPricesViewModel newInstance(MandiRepository repository) {
    return new MandiPricesViewModel(repository);
  }
}
