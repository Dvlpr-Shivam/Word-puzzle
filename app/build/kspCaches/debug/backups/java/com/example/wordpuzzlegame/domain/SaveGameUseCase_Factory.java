package com.example.wordpuzzlegame.domain;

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
public final class SaveGameUseCase_Factory implements Factory<SaveGameUseCase> {
  private final Provider<GameRepository> repositoryProvider;

  private SaveGameUseCase_Factory(Provider<GameRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public SaveGameUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static SaveGameUseCase_Factory create(Provider<GameRepository> repositoryProvider) {
    return new SaveGameUseCase_Factory(repositoryProvider);
  }

  public static SaveGameUseCase newInstance(GameRepository repository) {
    return new SaveGameUseCase(repository);
  }
}
