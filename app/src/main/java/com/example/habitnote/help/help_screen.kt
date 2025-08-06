package com.example.habitnote.help

import androidx.compose.foundation.Image
import androidx.compose.ui.unit.dp


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.core.provider.FontsContractCompat.Columns
import com.example.habitnote.R

@Composable
fun HelpScreen() {
    LazyColumn {
        item {
            TitleContainer()
            Spacer(modifier = Modifier.height(30.dp))
        }
        item {
            CustomHelpItem("Getting Started", "Basic app usage", R.drawable.help1)
        }
        item {
            CustomHelpItem("Privacy", "Your data & permissions", R.drawable.help2)
        }
        item {
            CustomHelpItem("Troubleshooting", "Fix common issues", R.drawable.help3)
        }
    }

}


@Composable
fun TitleContainer() {
    Box(

        modifier = Modifier.fillMaxWidth().background(colorResource(id = R.color.colorPrimary)).fillMaxHeight(0.3f),

    ){
        Column (modifier = Modifier.padding(30.dp)){
            Text("Help"
                , style =  TextStyle(fontSize = 20.sp, color = colorResource(id = R.color.black))
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text("User Guide", modifier = Modifier.padding( 5.dp)
                , style =  TextStyle(fontSize = 30.sp, color = colorResource(id = R.color.white))
            )
        }
    }
}

@Composable
fun  CustomHelpItem(
    title: String,
    subtitle: String,
    iconResId: Int
)  {
    Box(

        modifier = Modifier.padding(horizontal =  30.dp, vertical = 10.dp).fillMaxWidth().height(100.dp).clip(RoundedCornerShape(16.dp)).background(colorResource(id = R.color.colorPrimary))

        ){
       Row(modifier = Modifier.padding(10.dp).align(Alignment.CenterStart)) {

           Image(modifier = Modifier.size(50.dp), painter =  painterResource(id = iconResId), contentDescription = "Help")
           Spacer(modifier = Modifier.width(20.dp))
           Column ( modifier = Modifier.align(Alignment.CenterVertically))  {
               Text(title,
                    style =  TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Bold )
               )

               Text(subtitle
                   , style =  TextStyle(fontSize = 16.sp)
               )
           }
       }
    }
}