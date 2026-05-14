package com.jatrenamma.app.domain.usecase;

import com.jatrenamma.app.domain.repository.StoryRepository;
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
public final class GetStoriesUseCase_Factory implements Factory<GetStoriesUseCase> {
  private final Provider<StoryRepository> repositoryProvider;

  public GetStoriesUseCase_Factory(Provider<StoryRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetStoriesUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetStoriesUseCase_Factory create(Provider<StoryRepository> repositoryProvider) {
    return new GetStoriesUseCase_Factory(repositoryProvider);
  }

  public static GetStoriesUseCase newInstance(StoryRepository repository) {
    return new GetStoriesUseCase(repository);
  }
}
