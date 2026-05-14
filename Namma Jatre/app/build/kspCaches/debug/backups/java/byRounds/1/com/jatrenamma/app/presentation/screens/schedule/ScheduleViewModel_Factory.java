package com.jatrenamma.app.presentation.screens.schedule;

import com.jatrenamma.app.domain.usecase.GetEventsUseCase;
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
public final class ScheduleViewModel_Factory implements Factory<ScheduleViewModel> {
  private final Provider<GetEventsUseCase> getEventsUseCaseProvider;

  public ScheduleViewModel_Factory(Provider<GetEventsUseCase> getEventsUseCaseProvider) {
    this.getEventsUseCaseProvider = getEventsUseCaseProvider;
  }

  @Override
  public ScheduleViewModel get() {
    return newInstance(getEventsUseCaseProvider.get());
  }

  public static ScheduleViewModel_Factory create(
      Provider<GetEventsUseCase> getEventsUseCaseProvider) {
    return new ScheduleViewModel_Factory(getEventsUseCaseProvider);
  }

  public static ScheduleViewModel newInstance(GetEventsUseCase getEventsUseCase) {
    return new ScheduleViewModel(getEventsUseCase);
  }
}
