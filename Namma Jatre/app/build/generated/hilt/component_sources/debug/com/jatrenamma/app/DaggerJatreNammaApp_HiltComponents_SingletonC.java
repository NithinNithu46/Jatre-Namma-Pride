package com.jatrenamma.app;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.jatrenamma.app.data.repository.EventRepositoryImpl;
import com.jatrenamma.app.data.repository.LostFoundRepositoryImpl;
import com.jatrenamma.app.data.repository.MapRepositoryImpl;
import com.jatrenamma.app.data.repository.SafetyRepositoryImpl;
import com.jatrenamma.app.data.repository.StoryRepositoryImpl;
import com.jatrenamma.app.di.FirebaseModule_ProvideFirebaseStorageFactory;
import com.jatrenamma.app.di.FirebaseModule_ProvideFirestoreFactory;
import com.jatrenamma.app.domain.usecase.GetEventsUseCase;
import com.jatrenamma.app.domain.usecase.GetLostFoundItemsUseCase;
import com.jatrenamma.app.domain.usecase.GetStoriesUseCase;
import com.jatrenamma.app.domain.usecase.ReportLostItemUseCase;
import com.jatrenamma.app.presentation.MainActivity;
import com.jatrenamma.app.presentation.screens.lostfound.LostFoundViewModel;
import com.jatrenamma.app.presentation.screens.lostfound.LostFoundViewModel_HiltModules;
import com.jatrenamma.app.presentation.screens.map.MapViewModel;
import com.jatrenamma.app.presentation.screens.map.MapViewModel_HiltModules;
import com.jatrenamma.app.presentation.screens.safety.SafetyViewModel;
import com.jatrenamma.app.presentation.screens.safety.SafetyViewModel_HiltModules;
import com.jatrenamma.app.presentation.screens.schedule.ScheduleViewModel;
import com.jatrenamma.app.presentation.screens.schedule.ScheduleViewModel_HiltModules;
import com.jatrenamma.app.presentation.screens.stories.StoriesViewModel;
import com.jatrenamma.app.presentation.screens.stories.StoriesViewModel_HiltModules;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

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
public final class DaggerJatreNammaApp_HiltComponents_SingletonC {
  private DaggerJatreNammaApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static JatreNammaApp_HiltComponents.SingletonC create() {
    return new Builder().build();
  }

  public static final class Builder {
    private Builder() {
    }

    /**
     * @deprecated This module is declared, but an instance is not used in the component. This method is a no-op. For more, see https://dagger.dev/unused-modules.
     */
    @Deprecated
    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public JatreNammaApp_HiltComponents.SingletonC build() {
      return new SingletonCImpl();
    }
  }

  private static final class ActivityRetainedCBuilder implements JatreNammaApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public JatreNammaApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements JatreNammaApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public JatreNammaApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements JatreNammaApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public JatreNammaApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements JatreNammaApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public JatreNammaApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements JatreNammaApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public JatreNammaApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements JatreNammaApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public JatreNammaApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements JatreNammaApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public JatreNammaApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends JatreNammaApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends JatreNammaApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends JatreNammaApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends JatreNammaApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(ImmutableMap.<String, Boolean>of(LazyClassKeyProvider.com_jatrenamma_app_presentation_screens_lostfound_LostFoundViewModel, LostFoundViewModel_HiltModules.KeyModule.provide(), LazyClassKeyProvider.com_jatrenamma_app_presentation_screens_map_MapViewModel, MapViewModel_HiltModules.KeyModule.provide(), LazyClassKeyProvider.com_jatrenamma_app_presentation_screens_safety_SafetyViewModel, SafetyViewModel_HiltModules.KeyModule.provide(), LazyClassKeyProvider.com_jatrenamma_app_presentation_screens_schedule_ScheduleViewModel, ScheduleViewModel_HiltModules.KeyModule.provide(), LazyClassKeyProvider.com_jatrenamma_app_presentation_screens_stories_StoriesViewModel, StoriesViewModel_HiltModules.KeyModule.provide()));
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_jatrenamma_app_presentation_screens_stories_StoriesViewModel = "com.jatrenamma.app.presentation.screens.stories.StoriesViewModel";

      static String com_jatrenamma_app_presentation_screens_lostfound_LostFoundViewModel = "com.jatrenamma.app.presentation.screens.lostfound.LostFoundViewModel";

      static String com_jatrenamma_app_presentation_screens_safety_SafetyViewModel = "com.jatrenamma.app.presentation.screens.safety.SafetyViewModel";

      static String com_jatrenamma_app_presentation_screens_schedule_ScheduleViewModel = "com.jatrenamma.app.presentation.screens.schedule.ScheduleViewModel";

      static String com_jatrenamma_app_presentation_screens_map_MapViewModel = "com.jatrenamma.app.presentation.screens.map.MapViewModel";

      @KeepFieldType
      StoriesViewModel com_jatrenamma_app_presentation_screens_stories_StoriesViewModel2;

      @KeepFieldType
      LostFoundViewModel com_jatrenamma_app_presentation_screens_lostfound_LostFoundViewModel2;

      @KeepFieldType
      SafetyViewModel com_jatrenamma_app_presentation_screens_safety_SafetyViewModel2;

      @KeepFieldType
      ScheduleViewModel com_jatrenamma_app_presentation_screens_schedule_ScheduleViewModel2;

      @KeepFieldType
      MapViewModel com_jatrenamma_app_presentation_screens_map_MapViewModel2;
    }
  }

  private static final class ViewModelCImpl extends JatreNammaApp_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<LostFoundViewModel> lostFoundViewModelProvider;

    private Provider<MapViewModel> mapViewModelProvider;

    private Provider<SafetyViewModel> safetyViewModelProvider;

    private Provider<ScheduleViewModel> scheduleViewModelProvider;

    private Provider<StoriesViewModel> storiesViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    private GetLostFoundItemsUseCase getLostFoundItemsUseCase() {
      return new GetLostFoundItemsUseCase(singletonCImpl.lostFoundRepositoryImplProvider.get());
    }

    private ReportLostItemUseCase reportLostItemUseCase() {
      return new ReportLostItemUseCase(singletonCImpl.lostFoundRepositoryImplProvider.get());
    }

    private GetEventsUseCase getEventsUseCase() {
      return new GetEventsUseCase(singletonCImpl.eventRepositoryImplProvider.get());
    }

    private GetStoriesUseCase getStoriesUseCase() {
      return new GetStoriesUseCase(singletonCImpl.storyRepositoryImplProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.lostFoundViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.mapViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.safetyViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.scheduleViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.storiesViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(ImmutableMap.<String, javax.inject.Provider<ViewModel>>of(LazyClassKeyProvider.com_jatrenamma_app_presentation_screens_lostfound_LostFoundViewModel, ((Provider) lostFoundViewModelProvider), LazyClassKeyProvider.com_jatrenamma_app_presentation_screens_map_MapViewModel, ((Provider) mapViewModelProvider), LazyClassKeyProvider.com_jatrenamma_app_presentation_screens_safety_SafetyViewModel, ((Provider) safetyViewModelProvider), LazyClassKeyProvider.com_jatrenamma_app_presentation_screens_schedule_ScheduleViewModel, ((Provider) scheduleViewModelProvider), LazyClassKeyProvider.com_jatrenamma_app_presentation_screens_stories_StoriesViewModel, ((Provider) storiesViewModelProvider)));
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return ImmutableMap.<Class<?>, Object>of();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_jatrenamma_app_presentation_screens_schedule_ScheduleViewModel = "com.jatrenamma.app.presentation.screens.schedule.ScheduleViewModel";

      static String com_jatrenamma_app_presentation_screens_map_MapViewModel = "com.jatrenamma.app.presentation.screens.map.MapViewModel";

      static String com_jatrenamma_app_presentation_screens_safety_SafetyViewModel = "com.jatrenamma.app.presentation.screens.safety.SafetyViewModel";

      static String com_jatrenamma_app_presentation_screens_lostfound_LostFoundViewModel = "com.jatrenamma.app.presentation.screens.lostfound.LostFoundViewModel";

      static String com_jatrenamma_app_presentation_screens_stories_StoriesViewModel = "com.jatrenamma.app.presentation.screens.stories.StoriesViewModel";

      @KeepFieldType
      ScheduleViewModel com_jatrenamma_app_presentation_screens_schedule_ScheduleViewModel2;

      @KeepFieldType
      MapViewModel com_jatrenamma_app_presentation_screens_map_MapViewModel2;

      @KeepFieldType
      SafetyViewModel com_jatrenamma_app_presentation_screens_safety_SafetyViewModel2;

      @KeepFieldType
      LostFoundViewModel com_jatrenamma_app_presentation_screens_lostfound_LostFoundViewModel2;

      @KeepFieldType
      StoriesViewModel com_jatrenamma_app_presentation_screens_stories_StoriesViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.jatrenamma.app.presentation.screens.lostfound.LostFoundViewModel 
          return (T) new LostFoundViewModel(viewModelCImpl.getLostFoundItemsUseCase(), viewModelCImpl.reportLostItemUseCase(), singletonCImpl.lostFoundRepositoryImplProvider.get());

          case 1: // com.jatrenamma.app.presentation.screens.map.MapViewModel 
          return (T) new MapViewModel(singletonCImpl.mapRepositoryImplProvider.get());

          case 2: // com.jatrenamma.app.presentation.screens.safety.SafetyViewModel 
          return (T) new SafetyViewModel(singletonCImpl.safetyRepositoryImplProvider.get());

          case 3: // com.jatrenamma.app.presentation.screens.schedule.ScheduleViewModel 
          return (T) new ScheduleViewModel(viewModelCImpl.getEventsUseCase());

          case 4: // com.jatrenamma.app.presentation.screens.stories.StoriesViewModel 
          return (T) new StoriesViewModel(viewModelCImpl.getStoriesUseCase(), singletonCImpl.storyRepositoryImplProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends JatreNammaApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends JatreNammaApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends JatreNammaApp_HiltComponents.SingletonC {
    private final SingletonCImpl singletonCImpl = this;

    private Provider<FirebaseFirestore> provideFirestoreProvider;

    private Provider<FirebaseStorage> provideFirebaseStorageProvider;

    private Provider<LostFoundRepositoryImpl> lostFoundRepositoryImplProvider;

    private Provider<MapRepositoryImpl> mapRepositoryImplProvider;

    private Provider<SafetyRepositoryImpl> safetyRepositoryImplProvider;

    private Provider<EventRepositoryImpl> eventRepositoryImplProvider;

    private Provider<StoryRepositoryImpl> storyRepositoryImplProvider;

    private SingletonCImpl() {

      initialize();

    }

    @SuppressWarnings("unchecked")
    private void initialize() {
      this.provideFirestoreProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseFirestore>(singletonCImpl, 1));
      this.provideFirebaseStorageProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseStorage>(singletonCImpl, 2));
      this.lostFoundRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<LostFoundRepositoryImpl>(singletonCImpl, 0));
      this.mapRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<MapRepositoryImpl>(singletonCImpl, 3));
      this.safetyRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<SafetyRepositoryImpl>(singletonCImpl, 4));
      this.eventRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<EventRepositoryImpl>(singletonCImpl, 5));
      this.storyRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<StoryRepositoryImpl>(singletonCImpl, 6));
    }

    @Override
    public void injectJatreNammaApp(JatreNammaApp jatreNammaApp) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return ImmutableSet.<Boolean>of();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.jatrenamma.app.data.repository.LostFoundRepositoryImpl 
          return (T) new LostFoundRepositoryImpl(singletonCImpl.provideFirestoreProvider.get(), singletonCImpl.provideFirebaseStorageProvider.get());

          case 1: // com.google.firebase.firestore.FirebaseFirestore 
          return (T) FirebaseModule_ProvideFirestoreFactory.provideFirestore();

          case 2: // com.google.firebase.storage.FirebaseStorage 
          return (T) FirebaseModule_ProvideFirebaseStorageFactory.provideFirebaseStorage();

          case 3: // com.jatrenamma.app.data.repository.MapRepositoryImpl 
          return (T) new MapRepositoryImpl(singletonCImpl.provideFirestoreProvider.get());

          case 4: // com.jatrenamma.app.data.repository.SafetyRepositoryImpl 
          return (T) new SafetyRepositoryImpl(singletonCImpl.provideFirestoreProvider.get());

          case 5: // com.jatrenamma.app.data.repository.EventRepositoryImpl 
          return (T) new EventRepositoryImpl(singletonCImpl.provideFirestoreProvider.get());

          case 6: // com.jatrenamma.app.data.repository.StoryRepositoryImpl 
          return (T) new StoryRepositoryImpl(singletonCImpl.provideFirestoreProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
