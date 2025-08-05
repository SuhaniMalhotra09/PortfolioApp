package com.example.portfolio

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.portfolio.ui.theme.LightBlue2
import com.example.portfolio.ui.theme.black
import com.example.portfolio.ui.theme.blue2

@Composable
fun ContactScreen( ){
    androidx.compose.foundation.layout.Box(modifier = Modifier.fillMaxSize()){
        Column (modifier = Modifier.fillMaxSize().padding(25.dp)) {
            //Spacer(modifier = Modifier.height(30.dp))
            ProfileHeader()
            Column(
                modifier = Modifier.fillMaxSize().padding(16.dp)
            ) {
                Text(
                    "Contact me",
                    fontSize = 23.sp,
                    color = blue2,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                androidx.compose.foundation.layout.Box(
                    modifier = Modifier
                        .width(800.dp)
                        .height(70.dp)
                        .background(
                            LightBlue2,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(horizontal = 16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Icon(
                            imageVector = Icons.Default.Phone,
                            contentDescription = "phone icon",
                            tint = Color.Black,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("+91 7973182304",
                            fontSize = 20.sp,
                            color = black
                            )

                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
                androidx.compose.foundation.layout.Box(
                    modifier = Modifier
                        .width(800.dp)
                        .height(70.dp)
                        .background(
                            LightBlue2,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(horizontal = 16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Icon(
                            imageVector = Icons.Default.Email,
                            contentDescription = "Email",
                            tint = Color.Black,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("suhanimalhotra0903@gmail.com",
                            fontSize = 20.sp,
                            color = black
                        )

                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
                androidx.compose.foundation.layout.Box(
                    modifier = Modifier
                        .width(800.dp)
                        .height(70.dp)
                        .background(
                            LightBlue2,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(horizontal = 16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Github icon",
                            tint = Color.Black,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Github",
                            fontSize = 20.sp,
                            color = black
                        )

                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
                androidx.compose.foundation.layout.Box(
                    modifier = Modifier
                        .width(800.dp)
                        .height(70.dp)
                        .background(
                            LightBlue2,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(horizontal = 16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Linkedin icon",
                            tint = Color.Black,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Linkedin",
                            fontSize = 20.sp,
                            color = black
                        )

                    }
                }

            }

        }}}