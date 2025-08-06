package com.example.habitnote.me


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.habitnote.R
import com.example.habitnote.ThemeViewModel

@Composable
fun MeScreen(themeViewModel: ThemeViewModel) {
    val isDarkMode by themeViewModel.isDarkMode
    Column (
        modifier = Modifier.padding(10.dp)
    ){
        Text("Me",style = TextStyle(fontSize = 30.sp, fontWeight = FontWeight.Bold))
       Spacer(modifier = Modifier.height(10.dp))
       Row(
           verticalAlignment = Alignment.CenterVertically,
       ) {
           userProfilePic()
            Spacer(modifier = Modifier.width(10.dp))
           userInfo()
       }
        Spacer(modifier = Modifier.height(30.dp))
        Divider(color = Color.Black, thickness = 1.dp, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(10.dp))
        customListTile(Icons.Default.Lock ,"Dark Mode",{},"darkmode", isDarkMode) { themeViewModel.toggleTheme() }
        customListTile(Icons.Default.Lock,"Reset Password",{})
        Spacer(modifier = Modifier.height(10.dp))
        customListTile(Icons.Default.Settings,"Settings",{})
        Spacer(modifier = Modifier.height(10.dp))
        customListTile(Icons.Default.Info,"About",{})
        Spacer(modifier = Modifier.height(30.dp))
        logOutButton()

    }
}

@Composable
fun userProfilePic() {
    Box(
        modifier = Modifier
            .size(80.dp)
            .padding(4.dp)
    ) {
        // دائرة البروفايل الرمادية
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(Color.Gray),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "User Icon",
                tint = Color.White,
                modifier = Modifier.size(30.dp)
            )
        }

        // أيقونة Add العائمة فوق
        Box(
            modifier = Modifier
                .size(24.dp)
                .align(Alignment.BottomEnd) // مكانها فوق يمين
                .offset(x = 8.dp, y = (-8).dp) // تطلع فوق البوكس الرمادي
                .background(colorResource(id = R.color.colorPrimary), shape = CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.Add,
                contentDescription = "Add Icon",
                tint = Color.White,
                modifier = Modifier.size(14.dp)
            )
        }
    }
}



@Composable
fun userInfo() {
     Column (){
         Text("John Doe")
         Text("johndoe@gmail.com")
     }
}

@Composable
fun customListTile(
    leading: ImageVector,
    title: String,
    onclick: () -> Unit,
    type: String? = null,
    isDarkMode: Boolean = false,
    onToggle: ((Boolean) -> Unit)? = null
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .padding(horizontal = 20.dp, vertical = 5.dp)
            .fillMaxWidth()
            .clickable(
                indication = null, // يمنع تأثير الضغط
                interactionSource = remember { MutableInteractionSource() },
            ) { onclick() }
    ) {
        if (type == "darkmode") {
            Icon(
                painter = painterResource(id = R.drawable.mode),
                contentDescription = "Dark Mode",
                tint = Color.Black,
                modifier = Modifier.size(20.dp)
            )
        } else {
            Icon(
                imageVector = leading,
                contentDescription = title,
                tint = Color.Black,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.width(10.dp))

        if (type == "darkmode") {
            Text(title, modifier = Modifier.weight(1f))
            darkModeSwitch(
                checked = isDarkMode,
                onCheckedChange = { onToggle?.invoke(it) },
            )
        } else {
            Text(title)
        }
    }
}


@Composable
fun logOutButton(){
    Button(
        onClick = {},
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 5.dp),
        colors = ButtonDefaults.buttonColors(colorResource(id = R.color.colorPrimary)),
        shape = RoundedCornerShape(30.dp),
        contentPadding = PaddingValues(5.dp),
        content = {
            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 5.dp )
            ){
                Icon(    painter = painterResource(id = R.drawable.logout
                ), contentDescription = "Add", tint =  Color.White, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(10.dp))
                Text("Log Out")
            }
        }
    )
}

@Composable
fun darkModeSwitch( checked : Boolean, onCheckedChange : (Boolean) -> Unit) {
     Switch(
         checked = checked,
         onCheckedChange = onCheckedChange,
         colors = SwitchDefaults.colors(
             checkedTrackColor = colorResource(id = R.color.colorPrimary),
             checkedThumbColor = Color.White,
             uncheckedThumbColor = Color.Gray

         )
     )
}