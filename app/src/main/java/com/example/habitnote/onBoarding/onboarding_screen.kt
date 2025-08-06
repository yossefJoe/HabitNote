package com.example.habitnote.onBoarding

import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import com.example.habitnote.R
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.habitnote.ThemeViewModel
import com.example.habitnote.globalButton


@Composable
fun onBoardingScreen(navController: NavController, themeViewModel: ThemeViewModel, onFinish: () -> Unit) {
    val pagerState = rememberPagerState(pageCount = { 2 })

    val images = listOf(
        R.drawable.onboarding3,
        R.drawable.onboarding2
        )



    val labels = listOf(
        "Take Notes, Quickly capture what’s on your mind",
        "Have a look at the settings, Customize your experience"
    )

    Box(modifier = Modifier.padding(bottom = 50.dp).fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
               .background( color = colorResource(id= R.color.on_boarding)), // 👈 reserve space for WaveShape
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f)
            ) { page ->
                Box(
                    modifier = Modifier
                        .fillMaxHeight(0.5f)
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = images[page]),
                        contentDescription = "Page $page image",
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Text(
                text = labels[pagerState.currentPage].split(',')[0],
                style = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.Bold),
                modifier = Modifier.padding(16.dp, )
            )
            Text(
                text = labels[pagerState.currentPage].split(',')[1],
                style = TextStyle(fontSize = 18.sp),
                modifier = Modifier.padding(8.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))
            globalButton(onFinish,textColor = colorResource(id = R.color.white),buttonColor = colorResource(id = R.color.colorPrimary),"Create Account")
            globalButton(onFinish,textColor = colorResource(id = R.color.colorPrimary),buttonColor = Color.White, "Login")

        }
    }
}

