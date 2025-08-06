package com.example.habitnote.notes

import android.app.Application
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.sp

import android.widget.PopupMenu
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.habitnote.R

@Composable
fun AddNotesScreen(colorDialogeState : MutableState<Boolean>, navController: NavController,noteText: MutableState<String>, noteTitle: MutableState<String>, selectedColor: MutableState<Color>) {

  var  colors = listOf(
        Color.White, Color.Red, Color.Green, Color.Blue,
        Color.Yellow, Color.Cyan, Color.Magenta, Color.Gray,
        Color.LightGray
    )
    val colorMap = mapOf(
        Color.White to "White",
        Color.Red to "Red",
        Color.Green to "Green",
        Color.Blue to "Blue",
        Color.Yellow to "Yellow",
        Color.Cyan to "Cyan",
        Color.Magenta to "Magenta",
        Color.Gray to "Gray",
        Color.LightGray to "Light Gray"
    )

    ColorPickerDialog(colorDialogeState.value, { colorDialogeState.value = false }, { selectedColor.value = it}, selectedColor,colors )

       Column ( modifier = Modifier.padding(10.dp)){
           Row (
               verticalAlignment = Alignment.CenterVertically,
           ){
               Text(
                   text = "Note Color: ${colorMap[selectedColor.value] ?: "Unknown"}",
                   style = MaterialTheme.typography.bodyMedium
               )
               Spacer(modifier = Modifier.width(10.dp))
               ColorBox(20,selectedColor.value, Modifier.border(
                   width = if (selectedColor.value == Color.White) 3.dp else 1.dp,
                   color = if (selectedColor.value == Color.White) androidx.compose.ui.graphics.Color.Black else androidx.compose.ui.graphics.Color.LightGray,
                   shape = CircleShape
               ))
           }
           NoteTextField( modifier = Modifier
               .background(color = Color.White)
               .fillMaxWidth(), "Title","Title",  maxLines = 2, noteTitle, onValueChange = { noteTitle.value = it })
           Box(
               modifier = Modifier
                   .fillMaxSize()


           ) {
               Column(modifier = Modifier.fillMaxSize()) {
                   NoteTextField(
                       modifier = Modifier
                           .background(color = Color.White)
                           .fillMaxWidth()
                           .weight(1f) ,
                       type = "Note",
                       placeHolder = "Type something...",
                       maxLines = 50,
                       noteText = noteText,
                       onValueChange = { noteText.value = it }
                   )
               }
           }
       }
   }





@Composable
fun ColorPickerDialog(
    showDialog: Boolean,
    onDismiss: () -> Unit,
    onColorSelected: (Color) -> Unit,
    selectedColor: MutableState<Color>,
    colorList: List<Color>

) {
    val rows = colorList.chunked(5) // يقسم الألوان لصفوف فيها 5 عناصر
    if (showDialog) {
        AlertDialog(
            onDismissRequest = onDismiss,
            title = {
                Text("Choose Note Color")
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    rows.forEach { rowColors ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            rowColors.forEach { color ->
                               ColorBox(40,  color, Modifier  .border(
                                       width = if (color == selectedColor.value) 3.dp else 1.dp,
                                   color = if (color == selectedColor.value) androidx.compose.ui.graphics.Color.Black else  Color.Transparent,
                                   shape = CircleShape
                               )
                                   .clickable {
                                       onColorSelected(color)
                                   })

                            }
                            repeat(5 - rowColors.size) {
                                Spacer(modifier = Modifier.size(40.dp))
                            }
                        }
                    }
            }
            },
            confirmButton = {
                TextButton(onClick = onDismiss) {
                    Text("Save")
                }
             }
        )
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteTextField(modifier: Modifier,type: String,  placeHolder: String, maxLines: Int, noteText: MutableState<String> , onValueChange : (String) -> Unit) {
     var titleStyle = TextStyle(fontSize = 30.sp, fontWeight = FontWeight.Bold)
         var noteStyle = TextStyle( fontSize = 16.sp,fontWeight = FontWeight.Medium)
    TextField(
        textStyle =  (if (type == "Title") titleStyle else noteStyle),
        placeholder = { Text(placeHolder,style =   (if (type == "Title") titleStyle else noteStyle)  ) },
        value = noteText.value,
        onValueChange = onValueChange,
        maxLines = maxLines,
        modifier = modifier .background(Color.White, shape = RoundedCornerShape(0.dp)),
        colors = TextFieldDefaults.textFieldColors(
            containerColor = Color.White,
            unfocusedIndicatorColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent
        )
    )

}

@Composable
fun ColorBox(size: Int,color: Color, modifier: Modifier) {
    Box(
        modifier = modifier
            .size(size.dp)
            .clip(CircleShape)
            .background(color)

    )
}

@Composable
fun SaveNoteButton(onClick : () -> Unit = {}) {
    FloatingActionButton(
        shape =  CircleShape,
        containerColor = Color.Green,
        onClick = onClick
    ) {
        Icon(imageVector = Icons.Default.Check, contentDescription = "Add", tint = colorResource(id = R.color.white), modifier = Modifier.size(30.dp))
    }
}