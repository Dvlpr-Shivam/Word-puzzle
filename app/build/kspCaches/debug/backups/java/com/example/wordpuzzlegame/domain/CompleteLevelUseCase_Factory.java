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
public final class CompleteLevelUseCase_Factory implements Factory<CompleteLevelUseCase> {
  private final Provider<GameRepository> repositoryProvider;

  private CompleteLevelUseCase_Factory(Provider<GameRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public CompleteLevelUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static CompleteLevelUseCase_Factory create(Provider<GameRepository> repositoryProvider) {
    return new CompleteLevelUseCase_Factory(repositoryProvider);
  }

  public static CompleteLevelUseCase newInstance(GameRepository repository) {
    return new CompleteLevelUseCase(repository);
  }
}
