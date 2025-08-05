package com.example.portfolio

import android.app.AlertDialog
import android.location.GnssAntennaInfo.PhaseCenterOffset
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ButtonEx() {
    androidx.compose.foundation.layout.Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = { println("button was clicked") }
        ) {
            Text("Click me!!")
        }
    }
}

@Composable
fun CounterEx() {
    androidx.compose.foundation.layout.Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CounterExample()
    }}
@Composable
fun CounterExample(){
    var count by remember {mutableStateOf(0)}
    Column (
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ){
        Text("Count : $count",
            fontSize = 32.sp
            )
        Spacer(modifier = Modifier.height(16.dp))
        Row (
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ){
            Button(
                onClick = {
                    count--
                    println("decrease to $count")
                }
            ) {
                Text("Decrease")
            }
            Button(
                onClick = {
                    count++
                    println("increase to $count")
                }
            ) {
                Text("Increase")
            }
        }
    }
}

@Composable
fun ColorEx(){
    var isBlue  by remember { mutableStateOf(true) }

    val backgroundColor =
            if(isBlue==true){
                Color.Blue
                }
    else{Color.Red}
     Column (
         horizontalAlignment = Alignment.CenterHorizontally,
         modifier = Modifier.fillMaxWidth()

     ){
         androidx.compose.foundation.layout.Box (
             modifier = Modifier.size(150.dp).background(backgroundColor)
         ){  }
         Spacer(modifier = Modifier.height(16.dp))
         Button(
             onClick = {
//                 if(isBlue == true){
//                     isBlue = false
//                 }
//                 else if(isBlue == false){
//                     isBlue = true
//                 }
                 isBlue = !isBlue
             }
         ) { Text("Toggle color") }
     }
}
@Composable
fun Centerr(){
    androidx.compose.foundation.layout.Box (
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        ColorEx()
    }

}

@Composable
fun SimpleApp() {
    var firstNameOnScreen by remember { mutableStateOf("") }
    var lastNameOnScreen by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (firstNameOnScreen.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "Hello $firstNameOnScreen $lastNameOnScreen!",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Button(
            onClick = {
                showDialog = true
            }
        ) {
            Text("Add details")
        }
    }

    if(showDialog == true) {
        AddDetailBox(
            onSaveClick = { firstNameInDialog, lastNameInDialog ->
                firstNameOnScreen = firstNameInDialog
                lastNameOnScreen = lastNameInDialog
                showDialog = false
            },
            onCloseClick = {
                showDialog = false
            }
        )
    }}


@Composable
fun AddDetailBox(
    onSaveClick : (String, String) -> Unit,
    onCloseClick: () -> Unit
){

    var firstNameInDialog by remember { mutableStateOf("") }
    var lastNameInDialog by remember { mutableStateOf("") }
    AlertDialog(
        title = { Text("Add your details") },
        text = {
            Column {
                TextField(
                    value = firstNameInDialog,
                    onValueChange = { firstNameInDialog = it },
                    label = { Text("Enter First name") },
                    modifier = Modifier.fillMaxWidth()
                )
                TextField(
                    value = lastNameInDialog,
                    onValueChange = { lastNameInDialog = it },
                    label = { Text("Enter last name") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        onDismissRequest = {
            onCloseClick()
        },
        confirmButton = {
          Button(
              onClick ={
                  // calling the lambda function
                  // and send the data through the lambda
                  onSaveClick(firstNameInDialog, lastNameInDialog)
              }

          ) {
              Text("Save")
          }

        },
        dismissButton = {
            TextButton(
                onClick = {
                    onCloseClick()
                }
            ) {
                Text("Cancel")
            }
        }

    )
}




















