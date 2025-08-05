package com.example.portfolio

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun MainScreen(){
    var CurrentScreen by remember { mutableStateOf("Home") }
    Column (
        modifier = Modifier.fillMaxSize()
    ){
        androidx.compose.foundation.layout.Box(
            modifier = Modifier.weight(1f)
        ) {
            //place to call the screen as per the state
            when(CurrentScreen){
                "Home" -> HomeScreen()
                "Project" -> ProjectSreen()
                "Skill" -> skillscreen2()
                "Contact" -> ContactScreen()
            }
        }
        NavigationBar {
            NavigationBarItem(
                selected = if (CurrentScreen == "Home") true else false,
                onClick = { CurrentScreen = "Home"},
                icon = {Icon(Icons.Default.Home, contentDescription = "Home")},
                label = {Text("Home")}
            )
            NavigationBarItem(
                selected = if (CurrentScreen == "Project") true else false,
                onClick = {CurrentScreen = "Project"},
                icon = {Icon(Icons.Default.List, contentDescription = "Project")},
                label = {Text("Project")}
            )
            NavigationBarItem(
                    selected = if (CurrentScreen == "Skill") true else false,
            onClick = {CurrentScreen = "Skill"},
            icon = {Icon(Icons.Default.Build, contentDescription = "Skill")},
            label = {Text("Skill")}
            )
            NavigationBarItem(
                selected = if (CurrentScreen == "Contact") true else false,
                onClick = {CurrentScreen = "Contact"},
                icon = {Icon(Icons.Default.AccountCircle, contentDescription = "Contact")},
                label = {Text("Contact")}
            )
        }
    }
}