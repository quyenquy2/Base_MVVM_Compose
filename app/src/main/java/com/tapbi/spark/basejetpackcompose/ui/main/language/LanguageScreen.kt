package com.tapbi.spark.basejetpackcompose.ui.main.language

import android.app.Activity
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.tapbi.spark.basejetpackcompose.R
import com.tapbi.spark.basejetpackcompose.navigation.NavigationScreen
import com.tapbi.spark.basejetpackcompose.utils.LocaleUtils
import com.tapbi.spark.ui_common_sdk.components.ui.BaseHeader
import com.tapbi.spark.ui_common_sdk.components.ui.NormalText
import com.tapbi.spark.ui_common_sdk.foundation.AppTheme
import com.tapbi.spark.ui_common_sdk.foundation.grid_x1_5
import com.tapbi.spark.ui_common_sdk.foundation.grid_x2
import com.tapbi.spark.ui_common_sdk.foundation.grid_x2_25
import com.tapbi.spark.ui_common_sdk.foundation.grid_x3_75

@Composable
fun LanguageScreen(navController: NavController) {
    val viewModel = hiltViewModel<LanguageViewModel>()
    var currentLocale = ""
    val context = LocalContext.current
    val activity = context as? Activity

    Column(modifier = Modifier.fillMaxSize()) {
        BaseHeader(
            stringResource(R.string.languages),
            AppTheme.drawable.icBack,
            AppTheme.drawable.icDone, actionBack = {
                activity?.finish()
            },
            actionFinish = {
                activity?.let {
                    LocaleUtils.applyLocalInFirst(
                        it,
                        currentLocale
                    )
                    navController.navigate(NavigationScreen.OnboardScreen.route)
                }

            }
        )
        Spacer(modifier = Modifier.size(grid_x1_5))
        ShowListLanguages(selectLanguage = {
            currentLocale = it
        }, viewModel)
    }
}

@Composable
fun ShowListLanguages(selectLanguage: (String) -> Unit, viewModel: LanguageViewModel) {
    LaunchedEffect(Unit) {
        viewModel.getLanguages()
    }
    val list by viewModel.listLanguage.collectAsState()
    if (list.list.isNotEmpty()) {
        var selectedPosition by remember { mutableIntStateOf(list.posLanguageSelected) }
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(grid_x2)
                .background(
                    color = AppTheme.color.colorBgLanguage,
                    shape = RoundedCornerShape(grid_x2)
                )
        ) {
            items(list.list.size) { pos ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            selectedPosition = pos
                            selectLanguage.invoke(list.list[pos].codeLocale)
                        },
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    NormalText(
                        modifier = Modifier.padding(vertical = grid_x3_75, horizontal=grid_x2_25),
                        text = list.list[pos].nameLanguage
                    )
                    var tintIcon = AppTheme.color.color5A5D5D
                    tintIcon = if (selectedPosition == pos) {
                        AppTheme.color.colorFFD755
                    } else {
                        AppTheme.color.color5A5D5D
                    }
                    Image(
                        modifier = Modifier.padding(grid_x2_25),
                        painter = painterResource(id = AppTheme.drawable.icActiveRadio),
                        contentDescription = "check",
                        colorFilter = ColorFilter.tint(tintIcon)
                    )
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun Preview() {
//    LanguageScreen(rememberNavController())
}