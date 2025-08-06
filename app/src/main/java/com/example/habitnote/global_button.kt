package com.example.habitnote

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp

@Composable
fun globalButton(onClick: () -> Unit, textColor: Color, buttonColor: Color, text: String, isLoading: Boolean= false){
    Button(
        onClick =  if(isLoading) {
            {}
        } else onClick,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 5.dp),
        colors = ButtonDefaults.buttonColors(buttonColor),
        shape = RoundedCornerShape(30.dp),
        contentPadding = PaddingValues(5.dp),
        content = {
            if (isLoading) {
                CircularProgressIndicator(
                    color = textColor
                )
            } else {
                Text(text, style = TextStyle(color = textColor))
            }

        }
    )
}