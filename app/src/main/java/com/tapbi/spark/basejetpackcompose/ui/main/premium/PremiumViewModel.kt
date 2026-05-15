package com.tapbi.spark.basejetpackcompose.ui.main.premium

import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.billingclient.api.BillingClient
import com.ironman.spark.billing.BillingManager
import com.ironman.spark.billing.BillingManager.findBillingModel
import com.ironman.spark.billing.BillingModel
import com.tapbi.spark.basejetpackcompose.App
import com.tapbi.spark.basejetpackcompose.R
import com.tapbi.spark.basejetpackcompose.navigation.MainNavigator
import com.tapbi.spark.basejetpackcompose.ui.base.BaseViewModel
import com.tapbi.spark.basejetpackcompose.ui.main.MainActivity
import com.tapbi.spark.ui_common_sdk.components.ContentState
import com.tapbi.spark.ui_common_sdk.extension.showToast
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import timber.log.Timber
import javax.inject.Inject

class PremiumViewModel @Inject constructor(private val navigator: MainNavigator) :
    BaseViewModel() {
    private val _uiState = MutableStateFlow(PremiumUiState.EMPTY)
    val uiState = _uiState.asStateFlow()
    private val listSub = App.instance.resources.getStringArray(R.array.subscription_list).toList()
    fun updatePrice(billingModels: List<BillingModel>, activity: AppCompatActivity?) {
        if (activity == null) return
        var month = ""
        var year = ""
        var lifeTime = ""
        if (billingModels.isEmpty()) {
            _uiState.update {
                it.copy(
                    contentState = ContentState.ERROR
                )
            }
            return
        }
        billingModels.forEach { model ->
            val prices = BillingManager.getPriceForDisplay(
                activity,
                com.ironman.spark.billing.R.string.free_trial_then, model
            )
            var stringPrice = ""
            prices.forEach {
                stringPrice = stringPrice.plus(" ").plus(it)

            }
            when (model.productId) {
                listSub[0] -> month = stringPrice

                listSub[1] -> year = stringPrice

                activity.resources.getString(R.string.purchase_pro_id_permanently) -> lifeTime =
                    model.pricesOneTime ?: ""
            }
        }
        _uiState.update {
            it.copy(
                priceMonthly = month,
                priceYearly = year,
                priceLifeTime = lifeTime,
                contentState = ContentState.LOADED
            )
        }
    }

    fun onPurchaseMonth(activity: AppCompatActivity?){
        if(activity==null) return
        val billing = findBillingModel(listSub[0], BillingClient.ProductType.SUBS)
        onPurchase(billing,activity)
    }

    fun onPurchaseYear(activity: AppCompatActivity?){
        if(activity==null) return
        val billing = findBillingModel(listSub[1], BillingClient.ProductType.SUBS)
        onPurchase(billing,activity)
    }

    fun onPurchaseLifeTime(activity: AppCompatActivity?){
        if(activity==null) return
        val billing = findBillingModel(
            activity.resources.getString(R.string.purchase_pro_id_permanently),
            BillingClient.ProductType.INAPP
        )
        onPurchase(billing,activity)
    }

    fun onPurchase(billingSelected: BillingModel?, activity: AppCompatActivity) {
        if (billingSelected == null) {
            Toast.makeText(
                activity,
                activity.getString(com.ironman.spark.billing.R.string.billing_error_connection),
                Toast.LENGTH_SHORT
            )
                .show()
        } else {
            BillingManager.purchaseBilling(
                activity,
                billingSelected,
                activity as MainActivity
            )
        }
    }

    fun onClickRetry(activity: AppCompatActivity?) {
        if (activity == null) return
        if (BillingManager.checkBillingAvailable()) {
            BillingManager.refreshPurchase(
                needShowMessage = false,
                forceRefresh = false,
                onBillingListener = activity as MainActivity
            )
        } else {
            activity.showToast(activity.getString(com.ironman.spark.billing.R.string.billing_error_connection))
            BillingManager.retryBillingServiceIfNeeded(activity as MainActivity)
        }
    }

    fun popBackStack() {
        navigator.popBackStack()
    }
}