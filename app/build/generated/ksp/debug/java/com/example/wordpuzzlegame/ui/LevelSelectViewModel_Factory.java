package com.example.wordpuzzlegame.ui;

import com.example.wordpuzzlegame.domain.GetProgressUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class LevelSelectViewModel_Factory implements Factory<LevelSelectViewModel> {
  private final Provider<GetProgressUseCase> getProgressProvider;

  private LevelSelectViewModel_Factory(Provider<GetProgressUseCase> getProgressProvider) {
    this.getProgressProvider = getProgressProvider;
  }

  @Override
  public LevelSelectViewModel get() {
    return newInstance(getProgressProvider.get());
  }

  public static LevelSelectViewModel_Factory create(
      Provider<GetProgressUseCase> getProgressProvider) {
    return new LevelSelectViewModel_Factory(getProgressProvider);
  }

  public static LevelSelectViewModel newInstance(GetProgressUseCase getProgress) {
    return new LevelSelectViewModel(getProgress);
  }
}
