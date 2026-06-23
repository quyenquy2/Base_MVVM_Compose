package com.tapbi.spark.basejetpackcompose.di;

import com.tapbi.spark.basejetpackcompose.navigation.MainNavigator;
import com.tapbi.spark.basejetpackcompose.navigation.MainNavigatorImpl;
import com.tapbi.spark.basejetpackcompose.navigation.utils.InternalNavigation;
import com.tapbi.spark.basejetpackcompose.navigation.utils.RouteNavigation;

import javax.inject.Singleton;

import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;

@Module
@InstallIn(SingletonComponent.class)
public interface NavigationModule {
    @Binds
    @Singleton
    MainNavigator provideMainNavigator(MainNavigatorImpl MainNavigator);

    @Provides
    @Singleton
    public static RouteNavigation provideRouteNavigation() {
        return InternalNavigation.getInstance();
    }
}
