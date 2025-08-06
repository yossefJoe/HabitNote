package com.example.habitnote


import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(val route: String, val label: String, val icon: ImageVector) {
    object Notes : BottomNavItem("notes", "Notes", Icons.Default.List)
    object Me : BottomNavItem("me", "Me", Icons.Default.Person)
    object Help : BottomNavItem("help", "Help", Icons.Default.Info)
}
