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
public final class GetProgressUseCase_Factory implements Factory<GetProgressUseCase> {
  private final Provider<GameRepository> repositoryProvider;

  private GetProgressUseCase_Factory(Provider<GameRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetProgressUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetProgressUseCase_Factory create(Provider<GameRepository> repositoryProvider) {
    return new GetProgressUseCase_Factory(repositoryProvider);
  }

  public static GetProgressUseCase newInstance(GameRepository repository) {
    return new GetProgressUseCase(repository);
  }
}
