package com.example.assignmentcompose

import android.os.Bundle
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Indication
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AlertDialogDefaults.containerColor
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.integerResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.material3.TextButton
import androidx.compose.runtime.mutableStateListOf


class DashboardActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DashboardScreen()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview( showSystemUi = true)

@Composable
fun DashboardScreen(){
    var selectedIndex by remember { mutableStateOf(0) }
    var navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    var currentRoot = navBackStackEntry?.destination?.route?:"home"
    
    selectedIndex = when(currentRoot){
        "Home" -> 0
        "Setting" -> 1
        "Profile" -> 2
        else -> 0
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Dashboard", color = Color.White)
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorResource(R.color.purple_200)
                )

            )
        },
        bottomBar = {
            BottomAppBar(
                containerColor = colorResource(R.color.purple_200)
            ) {
                Row(Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceAround
                    ){

                    Column() {
                        Icon(
                            Icons.Default.Home,
                            contentDescription = "",
                            tint = if (selectedIndex == 0)
                                Color.White
                            else
                                Color.Black,
                            modifier = Modifier
                                .size(40.dp)
                                .clickable(
                                    indication = null,
                                    interactionSource = remember { MutableInteractionSource() },
                                ) {
                                    navController.navigate("home"){
                                        popUpTo(navController.graph.startDestinationId){
                                            saveState= true
                                        }
                                        launchSingleTop = true
                                        restoreState =true

                                    }
                                }
                        )
                        Spacer(Modifier.height(5.dp))
//                        Text("Home",
//                            color = if (selectedIndex==0)
//                            Color.White
//                            else
//                            Color.Black
//                        )
                        if (selectedIndex == 0)
                            Text("Home", color = colorResource(R.color.white))
                    }

                    Column() {
                        Icon(
                            Icons.Default.Settings,
                            contentDescription = "",
                            tint = if (selectedIndex == 1)
                                Color.White
                            else
                                Color.Black,
                            modifier = Modifier.size(40.dp).clickable(
                                indication = null,
                                interactionSource = remember { MutableInteractionSource() },
                            )
                            {
                                navController.navigate("setting"){
                                    popUpTo(navController.graph.startDestinationId){
                                        saveState= true
                                    }
                                    launchSingleTop = true
                                    restoreState =true

                                }
                            }
                        )
//                        Text(
//                            "Setting",
//                            color = if (selectedIndex == 0)
//                                Color.White
//                            else
//                                Color.Black
//                        )
                        if (selectedIndex == 1)
                            Text("Setting", color = Color.White)
                    }
                    Column() {
                        Icon(
                            Icons.Default.Person,
                            contentDescription = "",
                            tint = if (selectedIndex == 2)
                                Color.White
                            else
                                Color.Black,
                            modifier = Modifier.size(40.dp).clickable(
                                indication = null,
                                interactionSource = remember { MutableInteractionSource() },
                            )
                            {
                                navController.navigate("profile"){
                                    popUpTo(navController.graph.startDestinationId){
                                        saveState= true
                                    }
                                    launchSingleTop = true
                                    restoreState =true

                                }
                            }
                        )
//                        Text(
//                            "Profile",
//                            color = if (selectedIndex == 0)
//                                Color.White
//                            else
//                                Color.Black
//                        )
                        if (selectedIndex == 2)
                            Text("Profile", color = colorResource(R.color.white))
                    }
                    }
                }
        }
    ) { innerPadding ->
        NavHost(navController = navController,
            startDestination = "Home",
            modifier = Modifier.fillMaxSize().padding(innerPadding)){
            composable("Home") {
                HomeScreen()
            }
            composable("Setting"){
                CustomDialogBox()
            }
            composable("Profile"){
                ProfileScreen()
            }

        }
    }

}
@Composable
fun HomeScreen(){

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(Color.LightGray).height(200.dp)
    ) {
        items(100) { index ->

            Text(
                "iten $index in lazy column",
                modifier = Modifier.fillMaxWidth().padding(8.dp)
            )

        }
    }

}

@Composable
fun SettingScreen(){
    LazyRow(
        modifier = Modifier.fillMaxWidth().background(Color.LightGray).height(200.dp)
    ) {
        items(100) { index ->

            Text(
                "item $index in lazy row",
                modifier = Modifier.fillMaxWidth().padding(8.dp)
            )

        }
    }
}
@Composable
fun ProfileScreen(){

    var showDialog by remember { mutableStateOf(false) }
    var showActionDialog by remember { mutableStateOf(false) }
    var showUpdateDialog by remember { mutableStateOf(false) }
    var textValue by remember { mutableStateOf("") }
    var selectedIndex by remember { mutableStateOf(-1) }
    val itemList = remember { mutableStateListOf<String>() }


    Box(modifier = Modifier.fillMaxSize()) {

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            itemsIndexed(itemList) { index, item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .combinedClickable(
                            onClick = {},
                            onLongClick = {
                                selectedIndex = index
                                showActionDialog = true
                            }
                        )
                ) {
                    Text(
                        text = item,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }

        Button (
            onClick = { showDialog = true },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = "Add")
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Add Item") },
            text = {
                OutlinedTextField(
                    value = textValue,
                    onValueChange = { textValue = it },
                    label = { Text("Enter item") }
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (textValue.isNotBlank()) {
                            itemList.add(textValue)
                            textValue = ""
                            showDialog = false
                        }
                    }
                ) { Text("Add") }
            },
            dismissButton = {
                TextButton(
                    onClick = { showDialog = false }
                ) { Text("Cancel") }
            }
        )
    }

    if (showActionDialog) {
        AlertDialog(
            onDismissRequest = { showActionDialog = false },
            title = { Text("Choose Action") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showActionDialog = false
                        textValue = itemList[selectedIndex]
                        showUpdateDialog = true
                    }
                ) { Text("Update") }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        itemList.removeAt(selectedIndex)
                        showActionDialog = false
                    }
                ) { Text("Delete") }
            }
        )
    }

    if (showUpdateDialog) {
        AlertDialog(
            onDismissRequest = { showUpdateDialog = false },
            title = { Text("Update Item") },
            text = {
                OutlinedTextField(
                    value = textValue,
                    onValueChange = { textValue = it },
                    label = { Text("Update item") }
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (textValue.isNotBlank()) {
                            itemList[selectedIndex] = textValue
                            textValue = ""
                            showUpdateDialog = false
                        }
                    }
                ) { Text("Update") }
            },
            dismissButton = {
                TextButton(
                    onClick = { showUpdateDialog = false }
                ) { Text("Cancel") }
            }
        )
    }
}
