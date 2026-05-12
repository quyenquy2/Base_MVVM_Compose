package com.tapbi.spark.basejetpackcompose.di;

import android.app.Application;
import android.content.Context;

import androidx.navigation.NavController;

import com.tapbi.spark.basejetpackcompose.navigation.InternalNavigation;
import com.tapbi.spark.basejetpackcompose.navigation.RouteNavigation;
import com.tapbi.spark.basejetpackcompose.navigation.ScreenRoute;
import com.tapbi.spark.basejetpackcompose.ui.main.home.HomeViewModel;
import com.tapbi.spark.basejetpackcompose.ui.main.language.LanguageViewModel;
import com.tapbi.spark.basejetpackcompose.ui.main.onboard.OnboardViewModel;
import com.tapbi.spark.basejetpackcompose.ui.main.splash.SplashViewModel;

import javax.inject.Singleton;

import dagger.BindsInstance;
import dagger.Component;
import dagger.hilt.android.qualifiers.ApplicationContext;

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
                @BindsInstance Application application,
                @BindsInstance Context context,
                @BindsInstance NavController navController,
                @BindsInstance RouteNavigation routeNavigation
        );
    }

    static MainComponent build(
            Context context,
            NavController navController
    ) {
        Application application = (Application) context.getApplicationContext();
        InternalNavigation routeNavigation = InternalNavigation.getInstance();
        routeNavigation.setScreenRoute(ScreenRoute.HOME);
        return DaggerMainComponent.factory().build(
                application,
                application,
                navController,
                routeNavigation
        );
    }

    RouteNavigation routeNavigation();

    LanguageViewModel languageViewModel();

    HomeViewModel homeViewModel();

    OnboardViewModel onboardViewModel();

    SplashViewModel splashViewModel();
}
