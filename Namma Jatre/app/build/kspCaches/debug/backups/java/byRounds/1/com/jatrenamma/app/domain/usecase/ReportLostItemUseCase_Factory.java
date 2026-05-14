package com.jatrenamma.app.domain.usecase;

import com.jatrenamma.app.domain.repository.LostFoundRepository;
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
public final class ReportLostItemUseCase_Factory implements Factory<ReportLostItemUseCase> {
  private final Provider<LostFoundRepository> repositoryProvider;

  public ReportLostItemUseCase_Factory(Provider<LostFoundRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ReportLostItemUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static ReportLostItemUseCase_Factory create(
      Provider<LostFoundRepository> repositoryProvider) {
    return new ReportLostItemUseCase_Factory(repositoryProvider);
  }

  public static ReportLostItemUseCase newInstance(LostFoundRepository repository) {
    return new ReportLostItemUseCase(repository);
  }
}
