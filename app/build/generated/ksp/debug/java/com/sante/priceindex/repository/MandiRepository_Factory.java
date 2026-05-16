package com.sante.priceindex.repository;

import com.sante.priceindex.firebase.FirebaseMandiService;
import com.sante.priceindex.room.MandiPriceDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class MandiRepository_Factory implements Factory<MandiRepository> {
  private final Provider<FirebaseMandiService> firebaseServiceProvider;

  private final Provider<MandiPriceDao> mandiPriceDaoProvider;

  public MandiRepository_Factory(Provider<FirebaseMandiService> firebaseServiceProvider,
      Provider<MandiPriceDao> mandiPriceDaoProvider) {
    this.firebaseServiceProvider = firebaseServiceProvider;
    this.mandiPriceDaoProvider = mandiPriceDaoProvider;
  }

  @Override
  public MandiRepository get() {
    return newInstance(firebaseServiceProvider.get(), mandiPriceDaoProvider.get());
  }

  public static MandiRepository_Factory create(
      Provider<FirebaseMandiService> firebaseServiceProvider,
      Provider<MandiPriceDao> mandiPriceDaoProvider) {
    return new MandiRepository_Factory(firebaseServiceProvider, mandiPriceDaoProvider);
  }

  public static MandiRepository newInstance(FirebaseMandiService firebaseService,
      MandiPriceDao mandiPriceDao) {
    return new MandiRepository(firebaseService, mandiPriceDao);
  }
}
