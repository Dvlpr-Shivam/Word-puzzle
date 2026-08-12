package com.example.wordpuzzlegame.ui;

import androidx.lifecycle.SavedStateHandle;
import com.example.wordpuzzlegame.domain.CompleteLevelUseCase;
import com.example.wordpuzzlegame.domain.GetProgressUseCase;
import com.example.wordpuzzlegame.domain.SaveGameUseCase;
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
public final class GameViewModel_Factory implements Factory<GameViewModel> {
  private final Provider<SaveGameUseCase> saveGameProvider;

  private final Provider<GetProgressUseCase> getProgressProvider;

  private final Provider<CompleteLevelUseCase> completeLevelProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private GameViewModel_Factory(Provider<SaveGameUseCase> saveGameProvider,
      Provider<GetProgressUseCase> getProgressProvider,
      Provider<CompleteLevelUseCase> completeLevelProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.saveGameProvider = saveGameProvider;
    this.getProgressProvider = getProgressProvider;
    this.completeLevelProvider = completeLevelProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public GameViewModel get() {
    return newInstance(saveGameProvider.get(), getProgressProvider.get(), completeLevelProvider.get(), savedStateHandleProvider.get());
  }

  public static GameViewModel_Factory create(Provider<SaveGameUseCase> saveGameProvider,
      Provider<GetProgressUseCase> getProgressProvider,
      Provider<CompleteLevelUseCase> completeLevelProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new GameViewModel_Factory(saveGameProvider, getProgressProvider, completeLevelProvider, savedStateHandleProvider);
  }

  public static GameViewModel newInstance(SaveGameUseCase saveGame, GetProgressUseCase getProgress,
      CompleteLevelUseCase completeLevel, SavedStateHandle savedStateHandle) {
    return new GameViewModel(saveGame, getProgress, completeLevel, savedStateHandle);
  }
}
