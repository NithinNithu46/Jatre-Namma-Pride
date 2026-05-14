package com.jatrenamma.app.presentation.screens.safety;

import com.jatrenamma.app.domain.repository.SafetyRepository;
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
public final class SafetyViewModel_Factory implements Factory<SafetyViewModel> {
  private final Provider<SafetyRepository> safetyRepositoryProvider;

  public SafetyViewModel_Factory(Provider<SafetyRepository> safetyRepositoryProvider) {
    this.safetyRepositoryProvider = safetyRepositoryProvider;
  }

  @Override
  public SafetyViewModel get() {
    return newInstance(safetyRepositoryProvider.get());
  }

  public static SafetyViewModel_Factory create(
      Provider<SafetyRepository> safetyRepositoryProvider) {
    return new SafetyViewModel_Factory(safetyRepositoryProvider);
  }

  public static SafetyViewModel newInstance(SafetyRepository safetyRepository) {
    return new SafetyViewModel(safetyRepository);
  }
}
