package com.example.habitnote.auth

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun authTextField(hint: String, onValueChange: (String) -> Unit, value: String, prefix: ImageVector) {
   TextField(
       modifier = Modifier.fillMaxWidth().border(width = 1.dp, color = Color.Gray, shape = RoundedCornerShape(10.dp)),
       value = value,
       onValueChange = onValueChange,
       singleLine = true,
       maxLines = 1,
       placeholder = { Text(hint) },
       leadingIcon = {
           Icon(
               imageVector = prefix,
               contentDescription = null,
               tint = Color.Gray
           )
       },
       colors = TextFieldDefaults.textFieldColors(
           containerColor = Color.White,
           unfocusedIndicatorColor = Color.Transparent,
           focusedIndicatorColor = Color.Transparent,
           disabledIndicatorColor = Color.Transparent
       )
   )
}