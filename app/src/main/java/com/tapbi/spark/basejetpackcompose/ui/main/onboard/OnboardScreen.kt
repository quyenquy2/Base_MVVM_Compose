package com.tapbi.spark.basejetpackcompose.ui.main.onboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.tapbi.spark.basejetpackcompose.R
import com.tapbi.spark.basejetpackcompose.common.models.Onboard
import com.tapbi.spark.basejetpackcompose.navigation.NavigationScreen
import com.tapbi.spark.basejetpackcompose.ui.theme.AppTheme
import kotlinx.coroutines.launch
import mx.platacard.pagerindicator.PagerIndicator
import mx.platacard.pagerindicator.PagerIndicatorOrientation

@Composable
fun OnboardScreen(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize()) {
        val listOnBoard = listOf(
            Onboard(
                AppTheme.drawable.imgOnboard1,
                R.string.easy_to_create_your_own_call
            ),
            Onboard(
                AppTheme.drawable.imgOnboard2,
                R.string.enjoy_your_calling_experience
            ),
            Onboard(
                AppTheme.drawable.imgOnboard3,
                R.string.flash_effect_on_incoming_call
            )
        )
        val pagerState = rememberPagerState { listOnBoard.size }
        val coroutineScope = rememberCoroutineScope()
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.weight(1f)
        ) { page ->
            OnboardScreen(listOnBoard[page].image, listOnBoard[page].str)
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 30.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            PagerIndicator(
                modifier = Modifier.align(Alignment.CenterVertically),
                pagerState = pagerState,
                activeDotColor = AppTheme.color.colorFFD755,
                dotColor = Color.LightGray,
                dotCount = listOnBoard.size,
                orientation = PagerIndicatorOrientation.Horizontal
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                modifier = Modifier
                    .clickable {
                        if (pagerState.currentPage < pagerState.pageCount - 1) {
                            coroutineScope.launch {
                                pagerState.animateScrollToPage(pagerState.currentPage + 1)
                            }
                        } else navController.navigate(NavigationScreen.HomeScreen.route)
                    }
                    .border(
                        width = 2.dp,
                        color = AppTheme.color.colorFFD755,
                        shape = RoundedCornerShape(20.dp)
                    )
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                text = stringResource(R.string.next),
                color = AppTheme.color.colorFFD755,
                fontSize = 18.sp
            )
        }
        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .height(30.dp)
        )
    }

}

@Composable
fun OnboardScreen(image: Int, string: Int) {
    Column(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(image),
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentDescription = "Image"
        )
        Text(
            text = stringResource(string),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 30.dp, vertical = 100.dp),
            color = AppTheme.color.colorWhite, fontSize = 20.sp,
            textAlign = TextAlign.Center
        )
    }

}

@Preview(showBackground = true)
@Composable
fun Preview() {
    Column(modifier = Modifier.fillMaxSize()) {
        OnboardScreen(rememberNavController())
    }

}