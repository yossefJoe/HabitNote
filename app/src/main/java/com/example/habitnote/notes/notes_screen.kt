package com.example.habitnote.notes

import android.app.Application
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import com.example.habitnote.R

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.habitnote.BottomNavItem
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun NotesScreen() {
    val viewModel: NoteViewModel = viewModel(
        factory = ViewModelProvider.AndroidViewModelFactory(LocalContext.current.applicationContext as Application)
    )
    val notes by viewModel.notes.collectAsState( initial = null)

    when {
        notes == null -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = colorResource(id = R.color.colorPrimary)
                )
            }
        }

        notes!!.isEmpty() -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No Notes", style = MaterialTheme.typography.bodyMedium)
            }
        }

        else -> {
            LazyColumn(modifier = Modifier.padding(bottom = 40.dp)) {
                items(notes!!.size) { index ->
                    val note = notes!![index]
                    CustomNote(
                        title = note.title,
                        noteAddTime = formatWhatsAppTime(note.createdAt),
                        colorCode = note.color
                    )
                }
            }
        }
    }


}



@Composable
fun AddNotesFloatingActionButton( navController: NavController) {
   FloatingActionButton(
       shape =  CircleShape,
       containerColor = colorResource(id = R.color.colorPrimary),
       onClick = {
           navController.navigate("add_note")
       }) {
       Icon(imageVector = Icons.Default.Add, contentDescription = "Add", tint = colorResource(id = R.color.white), modifier = Modifier.size(30.dp))
   }
}

@Composable
fun CustomNote(title: String, noteAddTime: String, colorCode: Int) {
    Box(
        modifier = Modifier
            .padding(horizontal = 30.dp, vertical = 10.dp)
            .fillMaxWidth()
            .height(100.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color(colorCode)).border(
                width = if (Color(colorCode) == Color.White) 3.dp else 1.dp,
                color = if (Color(colorCode) == Color.White) androidx.compose.ui.graphics.Color.Black else Color.Transparent,
                shape = RoundedCornerShape(12.dp)
            )
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = 20.dp, vertical = 10.dp).align(Alignment.CenterStart)

        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(),
                        contentAlignment = Alignment.Center

            ){
                Text(
                    title,
                    style = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                )
            }
        }
        Text(
            noteAddTime,
            style = TextStyle(fontSize = 12.sp, color = Color.Black),
            modifier = Modifier
                .padding(12.dp)
                .align(Alignment.BottomEnd)
        )
    }
}

fun formatWhatsAppTime(timestamp: Long): String {
    val now = System.currentTimeMillis()
    val diff = now - timestamp
    val minutes = diff / (60 * 1000)
    val hours = diff / (60 * 60 * 1000)
    val days = diff / (24 * 60 * 60 * 1000)

    return when {
        days >= 2 -> {
            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            sdf.format(Date(timestamp)) // تاريخ عادي
        }
        days >= 1 -> "أمس"
        hours >= 1 -> "$hours ساعة"
        minutes >= 1 -> "$minutes دقيقة"
        else -> "الآن"
    }
}
