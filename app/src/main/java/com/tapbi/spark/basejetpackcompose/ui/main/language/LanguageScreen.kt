package com.tapbi.spark.basejetpackcompose.ui.main.language

import android.annotation.SuppressLint
import android.app.Activity
import android.util.Log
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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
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
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.tapbi.spark.basejetpackcompose.R
import com.tapbi.spark.basejetpackcompose.navigation.NavigationScreen
import com.tapbi.spark.basejetpackcompose.ui.component.BaseHeader
import com.tapbi.spark.basejetpackcompose.ui.theme.BgLanguage
import com.tapbi.spark.basejetpackcompose.ui.theme.Color5A5D5D
import com.tapbi.spark.basejetpackcompose.ui.theme.ColorFFD755
import com.tapbi.spark.basejetpackcompose.ui.theme.White
import com.tapbi.spark.basejetpackcompose.utils.LocaleUtils

@SuppressLint("ContextCastToActivity")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LanguageScreen(navController: NavController) {
    val viewModel = hiltViewModel<LanguageViewModel>()
    var currentLocale = ""
    val activity = (LocalContext.current as? Activity)

    Column(modifier = Modifier.fillMaxSize()) {
        BaseHeader(
            stringResource(R.string.languages),
            stringResource(R.string.setting),
            R.drawable.ic_back,
            R.drawable.ic_done, actionBack = {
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
        Spacer(modifier = Modifier.size(12.dp))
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
        var selectedPosition by remember { mutableIntStateOf(list.posLanguageSelected)   }
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .background(color = BgLanguage, shape = RoundedCornerShape(16.dp))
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

                    Text(
                        modifier = Modifier.padding(vertical = 30.dp, horizontal = 18.dp),
                        text = list.list[pos].nameLanguage,
                        color = White,
                        fontFamily = FontFamily(Font(R.font.sf_pro_display_regular)),
                        fontSize = 16.sp
                    )
                    var tintIcon = Color5A5D5D
                    tintIcon = if (selectedPosition == pos) {
                        ColorFFD755
                    } else {
                        Color5A5D5D
                    }
                    Image(
                        modifier = Modifier.padding(horizontal = 18.dp),
                        painter = painterResource(id = R.drawable.ic_actived_radio_button),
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