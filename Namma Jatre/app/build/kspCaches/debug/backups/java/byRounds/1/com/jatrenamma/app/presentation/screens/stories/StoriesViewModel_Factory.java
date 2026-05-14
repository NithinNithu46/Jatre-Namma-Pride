package com.jatrenamma.app.presentation.screens.stories;

import com.jatrenamma.app.domain.repository.StoryRepository;
import com.jatrenamma.app.domain.usecase.GetStoriesUseCase;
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
public final class StoriesViewModel_Factory implements Factory<StoriesViewModel> {
  private final Provider<GetStoriesUseCase> getStoriesUseCaseProvider;

  private final Provider<StoryRepository> storyRepositoryProvider;

  public StoriesViewModel_Factory(Provider<GetStoriesUseCase> getStoriesUseCaseProvider,
      Provider<StoryRepository> storyRepositoryProvider) {
    this.getStoriesUseCaseProvider = getStoriesUseCaseProvider;
    this.storyRepositoryProvider = storyRepositoryProvider;
  }

  @Override
  public StoriesViewModel get() {
    return newInstance(getStoriesUseCaseProvider.get(), storyRepositoryProvider.get());
  }

  public static StoriesViewModel_Factory create(
      Provider<GetStoriesUseCase> getStoriesUseCaseProvider,
      Provider<StoryRepository> storyRepositoryProvider) {
    return new StoriesViewModel_Factory(getStoriesUseCaseProvider, storyRepositoryProvider);
  }

  public static StoriesViewModel newInstance(GetStoriesUseCase getStoriesUseCase,
      StoryRepository storyRepository) {
    return new StoriesViewModel(getStoriesUseCase, storyRepository);
  }
}
