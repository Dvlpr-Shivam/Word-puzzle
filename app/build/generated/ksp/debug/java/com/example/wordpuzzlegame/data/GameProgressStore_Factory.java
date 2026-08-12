package com.example.wordpuzzlegame.data;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class GameProgressStore_Factory implements Factory<GameProgressStore> {
  private final Provider<Context> contextProvider;

  private GameProgressStore_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public GameProgressStore get() {
    return newInstance(contextProvider.get());
  }

  public static GameProgressStore_Factory create(Provider<Context> contextProvider) {
    return new GameProgressStore_Factory(contextProvider);
  }

  public static GameProgressStore newInstance(Context context) {
    return new GameProgressStore(context);
  }
}
