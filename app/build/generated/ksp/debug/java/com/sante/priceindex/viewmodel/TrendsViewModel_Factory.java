package com.sante.priceindex.viewmodel;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class TrendsViewModel_Factory implements Factory<TrendsViewModel> {
  @Override
  public TrendsViewModel get() {
    return newInstance();
  }

  public static TrendsViewModel_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static TrendsViewModel newInstance() {
    return new TrendsViewModel();
  }

  private static final class InstanceHolder {
    private static final TrendsViewModel_Factory INSTANCE = new TrendsViewModel_Factory();
  }
}
