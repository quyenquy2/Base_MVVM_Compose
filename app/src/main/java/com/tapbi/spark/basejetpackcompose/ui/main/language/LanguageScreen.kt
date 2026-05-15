package com.tapbi.spark.basejetpackcompose.ui.main.language

import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tapbi.spark.ads_sdk.screen.ViewAdsBannerLanguageScreen
import com.tapbi.spark.ads_sdk.screen.ViewAdsNativeLanguageScreen
import com.tapbi.spark.basejetpackcompose.R
import com.tapbi.spark.basejetpackcompose.common.models.Language
import com.tapbi.spark.basejetpackcompose.common.models.ListLanguage
import com.tapbi.spark.basejetpackcompose.utils.LocaleUtils
import com.tapbi.spark.ui_common_sdk.components.ContentState
import com.tapbi.spark.ui_common_sdk.components.ui.BaseHeader
import com.tapbi.spark.ui_common_sdk.components.ui.NormalText
import com.tapbi.spark.ui_common_sdk.components.ui.RadioApp
import com.tapbi.spark.ui_common_sdk.foundation.AppTheme
import com.tapbi.spark.ui_common_sdk.foundation.grid_x0_625
import com.tapbi.spark.ui_common_sdk.foundation.grid_x1_5
import com.tapbi.spark.ui_common_sdk.foundation.grid_x2
import com.tapbi.spark.ui_common_sdk.foundation.grid_x2_25
import com.tapbi.spark.ui_common_sdk.foundation.grid_x3_75

@Composable
fun LanguageScreen(viewModel: LanguageViewModel, isPro: Boolean) {
    val uiState = viewModel.uiState.collectAsStateWithLifecycle().value
    val context = LocalContext.current
    val activity = context as? AppCompatActivity
    LaunchedEffect(isPro) {
        viewModel.updatePremium(isPro)
    }
    BodyView(
        activity,
        uiState = uiState,
        onUpdateSelectedLocale = viewModel::updateSelectedLocale,
        onBackClick = viewModel::finishApp,
        onFinishClick = {
            activity?.let {
                LocaleUtils.applyLocalInFirst(it, uiState.selectedLocale)
                viewModel.navigateToOnboarding()
            }
        })
}

@Composable
private fun BodyView(
    activity: AppCompatActivity?,
    uiState: LanguageUiState,
    onUpdateSelectedLocale: (local: String, pos: Int) -> Unit = { _, _ -> },
    onBackClick: () -> Unit = {},
    onFinishClick: () -> Unit = {},
) {
    Column(modifier = Modifier.fillMaxSize()) {
        BaseHeader(
            title = stringResource(R.string.languages),
            AppTheme.drawable.icBack,
            AppTheme.drawable.icDone,
            actionBack = onBackClick,
            actionFinish = {
                if (uiState.selectedLocale.isNotEmpty()) {
                    onFinishClick()
                }
            }
        )
        Spacer(modifier = Modifier.size(grid_x1_5))
        ShowListLanguages(
            modifier = Modifier.weight(1f),
            contentState = uiState.contentState,
            listLanguage = uiState.data,
            onLanguageSelected = { code, pos ->
                onUpdateSelectedLocale(code, pos)
            }
        )
        ViewAdsNativeLanguageScreen(uiState.isPremium, activity)
    }
}

@Composable
fun ShowListLanguages(
    modifier: Modifier = Modifier,
    contentState: ContentState,
    listLanguage: ListLanguage,
    onLanguageSelected: (String, Int) -> Unit,
) {
    if (listLanguage.list.isNotEmpty()) {
        LazyColumn(
            modifier = modifier
                .fillMaxWidth()
                .padding(grid_x2)
                .background(
                    color = AppTheme.color.colorBgLanguage,
                    shape = RoundedCornerShape(grid_x2)
                )
        ) {
            itemsIndexed(
                items = listLanguage.list,
                key = { _, item -> item.codeLocale },
                contentType = { _, _ -> "language_item" }
            ) { index, language ->
                LanguageItem(
                    contentState = contentState,
                    language = language,
                    isSelected = listLanguage.posLanguageSelected == index,
                    onClick = {
                        onLanguageSelected(language.codeLocale, index)
                    }
                )
            }
        }
    }
}

@Composable
private fun LanguageItem(
    contentState: ContentState,
    language: Language,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = contentState.isLoaded, onClick = onClick),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Image(
            modifier = Modifier.padding(grid_x2_25),
            painter = painterResource(id = language.imNationalFlag),
            contentDescription = null,
        )

        NormalText(
            modifier = Modifier
                .weight(1f)
                .padding(vertical = grid_x3_75, horizontal = grid_x0_625),
            text = language.nameLanguage
        )

        RadioApp(isSelected = isSelected, modifier = Modifier.padding(grid_x2_25))
    }
}


@Preview(showBackground = true)
@Composable
private fun Preview() {
    BodyView(null, LanguageUiState.EMPTY)
}
