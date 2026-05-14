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
public final class GetLostFoundItemsUseCase_Factory implements Factory<GetLostFoundItemsUseCase> {
  private final Provider<LostFoundRepository> repositoryProvider;

  public GetLostFoundItemsUseCase_Factory(Provider<LostFoundRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetLostFoundItemsUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetLostFoundItemsUseCase_Factory create(
      Provider<LostFoundRepository> repositoryProvider) {
    return new GetLostFoundItemsUseCase_Factory(repositoryProvider);
  }

  public static GetLostFoundItemsUseCase newInstance(LostFoundRepository repository) {
    return new GetLostFoundItemsUseCase(repository);
  }
}
