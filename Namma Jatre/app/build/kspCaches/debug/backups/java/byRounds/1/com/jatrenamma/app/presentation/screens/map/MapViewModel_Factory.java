package com.jatrenamma.app.presentation.screens.map;

import com.jatrenamma.app.domain.repository.MapRepository;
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
public final class MapViewModel_Factory implements Factory<MapViewModel> {
  private final Provider<MapRepository> mapRepositoryProvider;

  public MapViewModel_Factory(Provider<MapRepository> mapRepositoryProvider) {
    this.mapRepositoryProvider = mapRepositoryProvider;
  }

  @Override
  public MapViewModel get() {
    return newInstance(mapRepositoryProvider.get());
  }

  public static MapViewModel_Factory create(Provider<MapRepository> mapRepositoryProvider) {
    return new MapViewModel_Factory(mapRepositoryProvider);
  }

  public static MapViewModel newInstance(MapRepository mapRepository) {
    return new MapViewModel(mapRepository);
  }
}
