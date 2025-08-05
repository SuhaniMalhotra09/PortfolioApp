package com.example.portfolio

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalMapOf
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun JustText() {
    Text("hey Suhani")
}


@Composable
fun TextWithModifier(){
    Text("hey suhani",
        modifier = Modifier
            .background(Color.Blue)
            .padding(50.dp),
        color = Color.White,
        fontSize = 50.sp

        )
}


@Composable
fun TextsInColoumn(){
    Column(
        modifier = Modifier
            .background(Color.Yellow)
            .padding(50.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ){
        Text("hey suhani", modifier = Modifier
            .padding(50.dp)
            .background(Color.Green)
        , fontSize = 40.sp)
        Text("app development", fontSize = 30.sp, color = Color.Red, modifier = Modifier
            .padding(30.dp)
            .background(Color.LightGray)
            )
    }

}

@Composable
fun TextsInRow(){
    Row (
        modifier = Modifier
            .background(Color.LightGray)
            .padding(50.dp)
            .fillMaxSize(),
        horizontalArrangement = Arrangement.End,
        verticalAlignment  = Alignment.Top

    ){
        Text("hey suhani", modifier = Modifier
            .padding(50.dp)
            .background(Color.Green)
            , fontSize = 40.sp)
        Text("app development", fontSize = 10.sp, color = Color.Red, modifier = Modifier
            .padding(30.dp)
            .background(Color.LightGray)
        )
    }

}


//ek ke upar ek overlap krne ke liye use box

@Composable
fun Box(){
     androidx.compose.foundation.layout.Box (
         modifier = Modifier.fillMaxSize(),
         contentAlignment = Alignment.Center
     ){
         Text("",
             modifier = Modifier
                 .fillMaxSize()
                 .background(Color.LightGray)
                 .padding(50.dp),
             color = Color.White
         )
     }
}


@Composable
fun Nested() {
    //to create a column holding a header content and the footer
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(50.dp)

    ) {
        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
                .background(Color.Blue)
        ) {
            Text(
                "HEADER", color = Color.White,
                modifier = Modifier.align(Alignment.Center), fontSize = 40.sp
            )

        }

        androidx.compose.foundation.layout.Box (
            modifier = Modifier
                .background(Color.LightGray)
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ){
            Text("Content area",
                color = Color.Black

                )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.DarkGray)
                .padding(10.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            androidx.compose.foundation.layout.Box(
                modifier = Modifier
                    .background(Color.Red)
                    .padding(8.dp)
            ) { Text("Button 1",
                color = Color.White)

            }
            androidx.compose.foundation.layout.Box(
                modifier = Modifier
                    .background(Color.Green)
                    .padding(8.dp)
            ) { Text("Button 2",
                color = Color.White)

            }
            androidx.compose.foundation.layout.Box(
                modifier = Modifier
                    .background(Color.Cyan)
                    .padding(8.dp)
            ) { Text("Button 3",
                color = Color.White)

            }
        }
    }
}

@Composable
fun card()
{
    androidx.compose.foundation.layout.Box(
        modifier = Modifier
            .padding(16.dp)
            .padding(top = 100.dp)
            .border(2.dp , Color.DarkGray)
            .background(Color.LightGray)
    ) {
        Column (
            modifier = Modifier
                .padding(16.dp)
        ){
            Text("DELETE CONFIRMATION",
                fontSize = 20.sp,
                modifier = Modifier
                    .fillMaxWidth(),
                color = Color.Red
                )

            Text("Are you sure you want to delete this item",
                modifier = Modifier.fillMaxWidth()
                    .padding(vertical = 8.dp)
                )

            Row (
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ){
                androidx.compose.foundation.layout.Box (
                    modifier = Modifier
                        .background(Color.Red)
                        .padding(horizontal = 20.dp, vertical = 15.dp)
                ){
                    Text("DELETE", color = Color.White)
                }
            }


        }
    }
}



