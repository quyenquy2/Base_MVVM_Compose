package com.tapbi.spark.basejetpackcompose.di;

import com.tapbi.spark.basejetpackcompose.navigation.utils.MainNavigator;
import com.tapbi.spark.basejetpackcompose.navigation.utils.MainNavigatorImpl;
import javax.inject.Singleton;

import dagger.Binds;
import dagger.Module;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;

@Module
@InstallIn(SingletonComponent.class)
public interface NavigationModule {
    @Binds
    @Singleton
    MainNavigator provideMainNavigator(MainNavigatorImpl MainNavigator);
}
