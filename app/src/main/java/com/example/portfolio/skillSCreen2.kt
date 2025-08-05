package com.example.portfolio

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.FlowColumnScopeInstance.weight
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsEndWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.portfolio.ui.theme.LightBlue2
import com.example.portfolio.ui.theme.LightGray2
import com.example.portfolio.ui.theme.LightGray4
import com.example.portfolio.ui.theme.blue
import com.example.portfolio.ui.theme.blue2
import com.example.portfolio.ui.theme.darkGray
import com.example.portfolio.ui.theme.white2

data class SkillsData(
    val imageIcon: Int = R.drawable.img,
    val name: String,
    val level: Float
)


@Composable
fun skillscreen2() {
    var showAddSkillDialog by remember { mutableStateOf(false) }
    var skills by remember {
        mutableStateOf(
            listOf(
                SkillsData(R.drawable.cpplogo, "C++", 0.6f),
                SkillsData(R.drawable.jpclogo, "Jetpack compose", 0.5f),
                SkillsData(R.drawable.clogocopy, "C", 0.9f),
                SkillsData(R.drawable.githublogo, "Github", 0.4f),
                SkillsData(R.drawable.kotlin, "Kotlin", 0.5f)
            )
        )
    }
    androidx.compose.foundation.layout.Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize().padding(25.dp)) {
//            Spacer(modifier = Modifier.height(40.dp))
            ProfileHeader()
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Text(
                    text = "My Skills",
                    fontSize = 20.sp,
                    color = blue,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                androidx.compose.foundation.layout.Box(modifier = Modifier.weight(1f)) {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        contentPadding = PaddingValues(4.dp, 4.dp, 4.dp, 80.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                       modifier = Modifier.fillMaxSize()

                    ) {
                        items(skills) { skill ->
                            SkillCard(skill = skill)
                        }
                    }
                }

                Button(
                    onClick = { showAddSkillDialog = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = blue2,
                        contentColor = white2
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add Skill",
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text("Add New Skill")
                }
            }
        //}

        if (showAddSkillDialog) {
            Alert(
                onAddSkill = { skillonscreen, complitiononscreen ->
                    val newSkill = SkillsData(
                        name = skillonscreen,
                        level = complitiononscreen
                    )
                    skills = skills + newSkill
                    showAddSkillDialog = false
                },
                onDismiss = {
                    showAddSkillDialog = false
                }
            )
        }
    }
}}




@Composable
fun SkillCard(skill: SkillsData) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = LightGray2)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {
            androidx.compose.foundation.layout.Box (
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .background(LightBlue2),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = skill.imageIcon),
                    contentDescription = null,
                    modifier = Modifier.size(36.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = skill.name,
                fontSize = 16.sp,
                color = Color.Black,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            LinearProgressIndicator(
                progress = skill.level,
                modifier = Modifier.fillMaxWidth(),
                color = blue,
                trackColor = LightGray4,
                strokeCap = StrokeCap.Square
            )

            Text(
                text = "${(skill.level * 100).toInt()}%",
                fontSize = 12.sp,
                color = darkGray,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
fun Alert(
    onAddSkill: (String, Float) -> Unit,
    onDismiss: () -> Unit
) {
    var skillname by remember { mutableStateOf("") }
    var complition by remember { mutableStateOf("") }

    AlertDialog(
        title = { Text("Add Skill") },
        text = {
            Column {
                TextField(
                    value = skillname,
                    onValueChange = { skillname = it },
                    label = { Text("Skill") },
                    modifier = Modifier.fillMaxWidth()
                )
                TextField(
                    value = complition,
                    onValueChange = { complition = it },
                    label = { Text("Completion (0.0 - 1.0)") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        onDismissRequest = { onDismiss() },
        confirmButton = {
            Button(onClick = {
                val complitiononscreen = complition.toFloatOrNull() ?: 0f
                onAddSkill(skillname, complitiononscreen)
            }) {
                Text("Add Skill")
            }
        },
        dismissButton = {
            TextButton(onClick = { onDismiss() }) {
                Text("Cancel")
            }
        }
    )
}
