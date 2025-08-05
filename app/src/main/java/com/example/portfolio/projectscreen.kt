package com.example.portfolio



import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*

import androidx.compose.material3.Text
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Alignment

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.portfolio.ui.theme.LightGray3
import com.example.portfolio.ui.theme.amberText
import com.example.portfolio.ui.theme.black
import com.example.portfolio.ui.theme.blue
import com.example.portfolio.ui.theme.greenText
import com.example.portfolio.ui.theme.lightAmber
import com.example.portfolio.ui.theme.lightGreen


data class ProjectData(
    val name:String,
    val techStack:String,
    val description:String,
    val completed:Boolean
)

@Composable
fun ProjectSreen() {
    var selectedCategoryInParent by remember { mutableStateOf("Completed") }
    var projects by remember {mutableStateOf(ProjectList)}
    var showAddDialog by remember {mutableStateOf(false)}
    var projectName by remember {mutableStateOf("")}
    var techStack by remember {mutableStateOf("")}
    var projectDescription by remember {mutableStateOf("")}
    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize().padding(25.dp)) {
            //Spacer(modifier = Modifier.height(40.dp))
            ProfileHeader()

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                ProjectCategoryTabs(
                    selectedCategoryInChild = selectedCategoryInParent,
                    selectedCategoryInParent = { sentCategory ->
                        selectedCategoryInParent = sentCategory
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))
                var filteredProjects = projects.filter {
                    if (selectedCategoryInParent == "Completed") {
                        it.completed
                    } else {
                        !it.completed
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
//                Button(
//                    onClick = { showAddDialog = true },
//                    modifier = Modifier.align(Alignment.CenterHorizontally)
//                ) {
//                    Text("Add Project")
//                }

                LazyColumn (
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ) {
                    items(filteredProjects) { project ->
                        ProjectCard(project = project)
                    }
                }
            }
        }
        Button(
            onClick = { showAddDialog = true },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text("Add Project")
        }
    }
    if(showAddDialog==true){
        AlertProjectDialog(
            onAddProject = {proejectnameinbox,techstackinbox,projectdiscriptioninbox ->
                projectName=proejectnameinbox
                techStack=techstackinbox
                projectDescription=projectdiscriptioninbox
                showAddDialog=false

                projects = projects + ProjectData(
                    name = projectName,
                    techStack = techStack,
                    description = projectDescription,
                    completed = true

                )

            },
            onDismiss = {
                showAddDialog=false
            }
        )
    }}


//Button(
//onClick = { showAddDialog = true },
//modifier = Modifier.align(Alignment.CenterHorizontally)
//) {
//    Text("Add Project")
//}

@Composable
fun ProjectCategoryTabs(
    selectedCategoryInChild: String,
    selectedCategoryInParent: (String) -> Unit
) {
    TabRow(
        selectedTabIndex = if (selectedCategoryInChild == "Completed") 0 else 1,
        modifier = Modifier.height(48.dp),
        containerColor = Color.White,
        contentColor = blue
    ) {
        Tab(
            selected = selectedCategoryInChild == "Completed",
            onClick = { selectedCategoryInParent("Completed") },
            text = { Text(text = "Completed") }
        )
        Tab(
            selected = selectedCategoryInChild == "In Progress",
            onClick = { selectedCategoryInParent("In Progress") },
            text = { Text(text = "In Progress") }
        )
    }
}
var ProjectList=listOf(
    ProjectData(
        name="CGPA Calculator",
        techStack = "Kotlin,Jetpack Compose",
        description = "app to calculate cgpa ",
        completed = true
    ),
    ProjectData(
        name="Dominos Meal Planner",
        techStack = "Kotlin,Jetpack Compose",
        description = "app to calculate cgpa ",
        completed = true
    ),
    ProjectData(
        name="Portfolio app",
        techStack = "Kotlin,Jetpack Compose",
        description = "app to calculate cgpa ",
        completed = false
    ),
    ProjectData(
        name="Shopping app",
        techStack = "Kotlin,Jetpack Compose",
        description = "app to calculate cgpa ",
        completed = false
    ),

    )
@Composable
fun ProjectCard(  project:ProjectData) {
    val backgroundColor = if (project.completed == true) lightGreen else lightAmber
    val statusTextColor = if (project.completed) greenText else amberText
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth()
            .clickable { expanded = !expanded },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = project.name,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = black
                    )
                    Text(
                        text = if (project.completed == true) "Completed" else "In Progress",
                        fontSize = 14.sp,
                        color = statusTextColor
                    )
                }
                IconButton(
                    onClick = { expanded = !expanded },
                ) {
                    Icon(
                        imageVector = if (expanded)
                            Icons.Default.KeyboardArrowUp
                        else
                            Icons.Default.KeyboardArrowDown,
                        contentDescription = if (expanded) "Collapse" else "Expand",
                        tint = black
                    )

                }
            }
            AnimatedVisibility(
                visible = if(expanded==true) true else false,
                enter= expandVertically(animationSpec=tween(200)),
                exit= shrinkVertically(animationSpec = tween(200)),

                ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Divider(color = LightGray3)
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Tech stack
                    Row() {
                        Text(
                            text = "Tech Stack:",
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.width(100.dp),
                            color = black
                        )
                        Text(
                            text = project.techStack,
                            color = black
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Description
                    Row() {
                        Text(
                            text = "Description:",
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.width(100.dp),
                            color = black
                        )
                        Text(
                            text = project.description,
                            color = black
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }

}
@Composable
fun AlertProjectDialog(
    onAddProject:(String,String,String)-> Unit,
    onDismiss:()->Unit
){
    var projectnameinbox by remember { mutableStateOf("") }
    var techstackinbox by remember { mutableStateOf("") }
    var projectdiscriptioninbox by remember { mutableStateOf("") }
    AlertDialog(
        title = {Text("Add Project Details")},
        text={
            Column{
                TextField(
                    value=projectnameinbox,
                    onValueChange = {projectnameinbox=it},
                    label={Text(" Project Name")},
                    modifier=Modifier.fillMaxWidth()
                )
                TextField(
                    value=techstackinbox,
                    onValueChange = {techstackinbox=it},
                    label={Text("Tech Stack")},
                    modifier = Modifier.fillMaxWidth()
                )
                TextField(
                    value=projectdiscriptioninbox,
                    onValueChange = {projectdiscriptioninbox=it},
                    label={Text("Project Discription")},
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        onDismissRequest = {
            onDismiss()
        },
        confirmButton = {
            Button(onClick={
                onAddProject(projectnameinbox,techstackinbox,projectdiscriptioninbox)
            }){
                Text("Add Project")
            }
        },
        dismissButton = {
            TextButton(
                onClick = {
                    onDismiss()

                }
            ) {
                Text("Cancel")
            }
        }
    )
}