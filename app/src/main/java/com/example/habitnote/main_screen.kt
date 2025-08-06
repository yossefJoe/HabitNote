package com.example.habitnote


import android.app.Application
import android.widget.Toast
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.habitnote.help.HelpScreen
import com.example.habitnote.me.MeScreen
import com.example.habitnote.notes.*

@Composable
fun MainScreen( themeViewModel: ThemeViewModel) {
    val navController = rememberNavController()
    var showColorDialog = remember { mutableStateOf(false) }
    var selectedColor = remember { mutableStateOf(Color.White) }
    var noteText = remember { mutableStateOf("") }
    var noteTitle = remember { mutableStateOf("") }
    // Observe the current route
    val currentRoute = navController.currentBackStackEntryFlow
        .collectAsState(initial = navController.currentBackStackEntry)
        .value?.destination?.route
    val viewModel: NoteViewModel = viewModel(
        factory = ViewModelProvider.AndroidViewModelFactory(LocalContext.current.applicationContext as Application)
    )
    val context = LocalContext.current

    Scaffold(
        bottomBar = {
            if (currentRoute != "add_note") {
                BottomNavBar(navController)             }
        },
        topBar = {
            if (currentRoute == "add_note") {
                AppBar(navController, showColorDialog)
            }        },
        floatingActionButton =  {
            if (currentRoute == BottomNavItem.Notes.route) {
                AddNotesFloatingActionButton( navController)
            }
            if (currentRoute == "add_note") {
                SaveNoteButton(   onClick = {
                    if (noteTitle.value.isEmpty() || noteText.value.isEmpty()) {
                        Toast.makeText(context, "Please enter a title and content", Toast.LENGTH_SHORT).show()
                    }
                    else{
                        val newNote = Note(title = noteTitle.value, content = noteText.value, color = selectedColor.value.toArgb())
                        viewModel.addNote(newNote)
                        Toast.makeText(context, "Note Added", Toast.LENGTH_SHORT).show()
//                        navController.navigate("notes") {
//                            popUpTo(0) // Clear the entire backstack
//                            launchSingleTop = true
//                        }
                        noteText.value = ""
                        noteTitle.value = ""
                        selectedColor.value = Color.White
                        navController.popBackStack()

                    }

                })
            }


        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.Notes.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(BottomNavItem.Notes.route) { NotesScreen() }
            composable(BottomNavItem.Me.route) { MeScreen(themeViewModel) }
            composable(BottomNavItem.Help.route) { HelpScreen() }
            composable("add_note") { AddNotesScreen(showColorDialog, navController, noteText, noteTitle, selectedColor) }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBar( navController: NavController , colorDialogeState : MutableState<Boolean>) {
    var colorState  = colorDialogeState
    TopAppBar(
        title = {
            Text(text = "Add Note")
        },
        actions = {
   if (navController.currentBackStackEntry?.destination?.route == "add_note") {
       IconButton(onClick = {
           colorState.value = true

       }) {
           Icon(
               painter = painterResource(id = R.drawable.color_icon),
               contentDescription = "Back",
               tint = colorResource(id = R.color.colorPrimary)
           )
       }
   }
            else {
                IconButton(onClick = {  }) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Add",
                        tint = colorResource(id = R.color.colorPrimary)
                    )
                }
            }

        },
        navigationIcon = {
            IconButton(onClick = { navController.popBackStack() }) {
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


