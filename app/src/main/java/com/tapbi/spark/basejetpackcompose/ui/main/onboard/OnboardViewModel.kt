package com.tapbi.spark.basejetpackcompose.ui.main.onboard

import androidx.lifecycle.viewModelScope
import com.tapbi.spark.basejetpackcompose.R
import com.tapbi.spark.basejetpackcompose.common.models.Onboard
import com.tapbi.spark.basejetpackcompose.navigation.MainNavigator
import com.tapbi.spark.basejetpackcompose.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class OnboardViewModel @Inject constructor(private val splashNavigator: MainNavigator) :
    BaseViewModel() {
    val listOnboard = MutableStateFlow(listOf<Onboard>())
    fun getOnboard() {
        viewModelScope.launch(Dispatchers.IO + CoroutineExceptionHandler { _, _ ->
            listOnboard.value = arrayListOf()
        }) {
            val listOnBoard = listOf(
                Onboard(
                    R.drawable.onboarding_image_1,
                    R.string.easy_to_create_your_own_call
                ),
                Onboard(
                    R.drawable.onboarding_image_2,
                    R.string.enjoy_your_calling_experience
                ),
                Onboard(
                    R.drawable.onboarding_image_3,
                    R.string.flash_effect_on_incoming_call
                )
            )
            listOnboard.value = listOnBoard
        }
    }

    internal fun openLanguageFromSplash() {
        splashNavigator.openHomeFromOnboard()
    }

    init {
        getOnboard()
    }

}