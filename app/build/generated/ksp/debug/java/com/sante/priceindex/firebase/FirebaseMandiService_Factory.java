package com.sante.priceindex.firebase;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class FirebaseMandiService_Factory implements Factory<FirebaseMandiService> {
  private final Provider<Context> contextProvider;

  public FirebaseMandiService_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public FirebaseMandiService get() {
    return newInstance(contextProvider.get());
  }

  public static FirebaseMandiService_Factory create(Provider<Context> contextProvider) {
    return new FirebaseMandiService_Factory(contextProvider);
  }

  public static FirebaseMandiService newInstance(Context context) {
    return new FirebaseMandiService(context);
  }
}
