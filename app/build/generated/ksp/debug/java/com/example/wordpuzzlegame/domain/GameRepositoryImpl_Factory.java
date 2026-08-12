package com.example.wordpuzzlegame.domain;

import com.example.wordpuzzlegame.data.GameProgressStore;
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
public final class GameRepositoryImpl_Factory implements Factory<GameRepositoryImpl> {
  private final Provider<GameProgressStore> progressStoreProvider;

  private GameRepositoryImpl_Factory(Provider<GameProgressStore> progressStoreProvider) {
    this.progressStoreProvider = progressStoreProvider;
  }

  @Override
  public GameRepositoryImpl get() {
    return newInstance(progressStoreProvider.get());
  }

  public static GameRepositoryImpl_Factory create(
      Provider<GameProgressStore> progressStoreProvider) {
    return new GameRepositoryImpl_Factory(progressStoreProvider);
  }

  public static GameRepositoryImpl newInstance(GameProgressStore progressStore) {
    return new GameRepositoryImpl(progressStore);
  }
}
