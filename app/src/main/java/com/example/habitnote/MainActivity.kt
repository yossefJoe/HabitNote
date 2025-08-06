package com.example.habitnote

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.habitnote.auth.SignInScreen
import com.example.habitnote.onBoarding.onBoardingScreen
import com.example.habitnote.ui.theme.HabitNoteTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private lateinit var dataStore: DataStoreManager

    override fun onCreate(savedInstanceState: Bundle?) {
        val themeViewModel = ThemeViewModel()
        setTheme(R.style.Theme_HabitNote)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        dataStore = DataStoreManager(applicationContext) // <-- هنا بننشئه

        setContent {
            val isDarkMode by themeViewModel.isDarkMode
             val navController = rememberNavController()

            AppNavigator(dataStore, themeViewModel)

    }
}
}


@Composable
fun AppNavigator(dataStore: DataStoreManager, themeViewModel: ThemeViewModel) {
    val navController = rememberNavController()

    val onboardingSeen by dataStore.onboardingSeen.collectAsState(initial = false)
    val isLoggedIn by dataStore.isLoggedIn.collectAsState(initial = false)

    // نحسب startDestination بناءً على القيم
    val startDestination = remember(onboardingSeen, isLoggedIn) {
        when {
            !onboardingSeen -> "onboarding"
            isLoggedIn -> "main"
            else -> "signInScreen"
        }
    }

    HabitNoteTheme(darkTheme = themeViewModel.isDarkMode.value) {
        NavHost(navController = navController, startDestination = startDestination) {
            composable("onboarding") {
                onBoardingScreen(
                    navController = navController,
                    themeViewModel = themeViewModel,
                    onFinish = {
                        // لما المستخدم يخلص onboarding
                        CoroutineScope(Dispatchers.IO).launch {
                            dataStore.setOnboardingSeen(true)
                        }
                        navController.navigate("signInScreen") {
                            popUpTo("onboarding") { inclusive = true }
                        }
                    }
                )
            }

            composable("signInScreen") {
                SignInScreen(
                    onLoginSuccess = {
                        CoroutineScope(Dispatchers.IO).launch {
                            dataStore.setLoggedIn(true)
                        }
                        navController.navigate("main") {
                            popUpTo("signInScreen") { inclusive = true }
                        }
                    }
                )
            }

            composable("main") {
                MainScreen(themeViewModel)
            }
        }
    }
}
