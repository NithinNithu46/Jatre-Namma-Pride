package com.jatrenamma.app.data.repository;

import com.google.firebase.firestore.FirebaseFirestore;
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
public final class SafetyRepositoryImpl_Factory implements Factory<SafetyRepositoryImpl> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  public SafetyRepositoryImpl_Factory(Provider<FirebaseFirestore> firestoreProvider) {
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public SafetyRepositoryImpl get() {
    return newInstance(firestoreProvider.get());
  }

  public static SafetyRepositoryImpl_Factory create(Provider<FirebaseFirestore> firestoreProvider) {
    return new SafetyRepositoryImpl_Factory(firestoreProvider);
  }

  public static SafetyRepositoryImpl newInstance(FirebaseFirestore firestore) {
    return new SafetyRepositoryImpl(firestore);
  }
}
