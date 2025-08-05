package com.example.portfolio

import android.icu.text.CaseMap.Title
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardDefaults.cardColors
import androidx.compose.material3.CardDefaults.cardElevation
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MovableContent
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Black
import androidx.compose.ui.graphics.Color.Companion.Blue
import androidx.compose.ui.graphics.Color.Companion.Red
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.provider.FontsContractCompat.Columns
import com.example.portfolio.ui.theme.blue
import com.example.portfolio.ui.theme.blue2
import com.example.portfolio.ui.theme.darkGray
import com.example.portfolio.ui.theme.lightGray
import com.example.portfolio.ui.theme.white



@Composable
fun HomeScreen (){
    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(25.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        ProfileHeader()
//this column is made for the content area to keep all the content
        //different from the profile and the bottom bar
        Column (
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 40.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)

        ) {
            SectionTitle("Bio")

            ContentCard {
                Text(
                    "Hi, I am Suhani , I am a second year student at thapar university. I aspire to be an android app developer",
                    fontSize = 16.sp,
                    color = Black,
                )

            }
            SectionTitle("Education")

            ContentCard {
                Column(modifier = Modifier.fillMaxWidth()) {

                    // 1st Item
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "BE in Computer Science",
                            color = Color.Black,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text("TIET", color = Color.DarkGray, fontSize = 14.sp)
                        Text("2024 - 2028", color = Color.DarkGray, fontSize = 14.sp)
                        Divider(modifier = Modifier.padding(8.dp), color = Color.LightGray)
                    }

                    // 2nd Item
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "Android App Certification",
                            color = Color.Black,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text("Humble Coders", color = Color.DarkGray, fontSize = 14.sp)
                        Text("2025", color = Color.DarkGray, fontSize = 14.sp)
                        Divider(modifier = Modifier.padding(8.dp), color = Color.LightGray)
                    }

                    // 3rd Item
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "Kotlin Masterclass",
                            color = Color.Black,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text("Humble Coders", color = Color.DarkGray, fontSize = 14.sp)
                        Text("2025", color = Color.DarkGray, fontSize = 14.sp)
                        Divider(modifier = Modifier.padding(8.dp), color = Color.LightGray)
                    }

                }

            }
            SectionTitle("Achievements")

        }
            }

        }








@Composable
fun ProfileHeader(){
    Card (
        modifier = Modifier
            .padding(horizontal = 5.dp, vertical = 8.dp)
            .fillMaxWidth(),
        colors = cardColors(containerColor = white),
        elevation = cardElevation(8.dp)

    ){
        Column (
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Image(
                painter = painterResource(id = R.drawable.suhani),
                contentDescription = "Profile picture",
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop


            )
            //spacer is used to provide space between vo 2 things jinke beech mein likha gya hai
            Spacer(modifier = Modifier .height(15.dp))
            Text("Suhani Malhotra",
                color = blue2,
                textAlign = TextAlign.Center,
                style = typography.headlineSmall
            )
            Text("Android Developer",
                color = darkGray,
                style = typography.bodyLarge,
                textAlign = TextAlign.Center
                )
        }

    }

}



@Composable
fun SectionTitle(title: String){
    Text(title,
        color = blue,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier
            .padding(bottom = 4.dp)
        )
}


@Composable
fun ContentCard(content: @Composable () -> Unit){
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = lightGray),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        androidx.compose.foundation.layout.Box(
            modifier = Modifier.padding(16.dp)
        ) {
            content()
        }
    }
}
