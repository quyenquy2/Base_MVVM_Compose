package com.tapbi.spark.basejetpackcompose.di;

import androidx.navigation.NavController;

import com.tapbi.spark.basejetpackcompose.navigation.utils.InternalNavigation;
import com.tapbi.spark.basejetpackcompose.navigation.utils.RouteNavigation;
import com.tapbi.spark.basejetpackcompose.navigation.utils.ScreenRoute;

import javax.inject.Singleton;

import dagger.BindsInstance;
import dagger.Component;

@Singleton
@Component(
        modules = {
                NavigationModule.class,
                AppModule.class
        }
)
public interface MainComponent {
    @Component.Factory
    interface Factory {
        MainComponent build(
                @BindsInstance NavController navController
        );
    }

    static MainComponent build(
            NavController navController
    ) {
        InternalNavigation routeNavigation = InternalNavigation.getInstance();
        routeNavigation.setScreenRoute(ScreenRoute.HOME);
        return DaggerMainComponent.factory().build(navController);
    }

    RouteNavigation routeNavigation();
}
