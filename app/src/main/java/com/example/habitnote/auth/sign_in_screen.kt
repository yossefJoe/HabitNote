package com.example.habitnote.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.habitnote.R
import com.example.habitnote.globalButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignInScreen(onLoginSuccess: () -> Unit) {
    val email = remember { mutableStateOf("") }
    val password = remember { mutableStateOf("") }
    val isLoading = remember { mutableStateOf(false) }
   Scaffold(

       topBar =  {
           TopAppBar(
               title = {
                   Text("Sign In")
               },
               navigationIcon = {
                   IconButton(onClick = {  }) {
                       Icon(
                           imageVector = Icons.Default.ArrowBack,
                           contentDescription = "Back",
                           tint = colorResource(id = R.color.colorPrimary)
                       )
                   }
               },
               colors = TopAppBarDefaults.topAppBarColors(
                   containerColor = Color.White
               )
           )
       }
   ){ paddingValues ->
    Column (
        modifier    = Modifier.fillMaxSize()
            .padding(paddingValues)
            .padding(20.dp)
    )
    {
        Spacer(modifier = Modifier.height(20.dp))
        Text("Welcome Back!", style = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.Bold))
        Text("Please login with your credintials", style = TextStyle(fontSize = 18.sp))
        Spacer(modifier = Modifier.height(40.dp))

        authTextField("Email", onValueChange = { email.value = it }, value = email.value, prefix = Icons.Default.Email)
        Spacer(modifier = Modifier.height(10.dp))
        authTextField("Password", onValueChange = { password.value = it }, value = password.value, prefix = Icons.Default.Lock)
        TextButton(onClick = {
        }, modifier = Modifier.align(Alignment.End)){
            Text("Forgot Password?", style = TextStyle(fontSize = 18.sp, color = Color.Black))
        }
        Spacer(modifier = Modifier.height(40.dp))
        Text("Don't have an account yet ?", style = TextStyle(fontSize = 18.sp))
        TextButton(onClick = {
        }, modifier = Modifier.align(Alignment.Start)){
            Text("Create account", style = TextStyle(fontSize = 18.sp, color = colorResource(id = R.color.colorPrimary), textDecoration = TextDecoration.Underline))
        }
        Spacer( modifier = Modifier.height(50.dp))
        globalButton(   onClick = {
            isLoading.value = true
            onLoginSuccess()
        }, textColor = colorResource(id = R.color.white),buttonColor = colorResource(id = R.color.colorPrimary),"Log In", isLoading.value)
    }
   }
}

