package com.jatrenamma.app.presentation.screens.lostfound;

import com.jatrenamma.app.domain.repository.LostFoundRepository;
import com.jatrenamma.app.domain.usecase.GetLostFoundItemsUseCase;
import com.jatrenamma.app.domain.usecase.ReportLostItemUseCase;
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
public final class LostFoundViewModel_Factory implements Factory<LostFoundViewModel> {
  private final Provider<GetLostFoundItemsUseCase> getLostFoundItemsUseCaseProvider;

  private final Provider<ReportLostItemUseCase> reportLostItemUseCaseProvider;

  private final Provider<LostFoundRepository> repositoryProvider;

  public LostFoundViewModel_Factory(
      Provider<GetLostFoundItemsUseCase> getLostFoundItemsUseCaseProvider,
      Provider<ReportLostItemUseCase> reportLostItemUseCaseProvider,
      Provider<LostFoundRepository> repositoryProvider) {
    this.getLostFoundItemsUseCaseProvider = getLostFoundItemsUseCaseProvider;
    this.reportLostItemUseCaseProvider = reportLostItemUseCaseProvider;
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public LostFoundViewModel get() {
    return newInstance(getLostFoundItemsUseCaseProvider.get(), reportLostItemUseCaseProvider.get(), repositoryProvider.get());
  }

  public static LostFoundViewModel_Factory create(
      Provider<GetLostFoundItemsUseCase> getLostFoundItemsUseCaseProvider,
      Provider<ReportLostItemUseCase> reportLostItemUseCaseProvider,
      Provider<LostFoundRepository> repositoryProvider) {
    return new LostFoundViewModel_Factory(getLostFoundItemsUseCaseProvider, reportLostItemUseCaseProvider, repositoryProvider);
  }

  public static LostFoundViewModel newInstance(GetLostFoundItemsUseCase getLostFoundItemsUseCase,
      ReportLostItemUseCase reportLostItemUseCase, LostFoundRepository repository) {
    return new LostFoundViewModel(getLostFoundItemsUseCase, reportLostItemUseCase, repository);
  }
}
