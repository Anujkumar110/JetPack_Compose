package com.example.assignmentcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class CustomDialog : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CustomDialogBox()
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun CustomDialogBoxPreview() {
    CustomDialogBox()
}

@Composable
fun CustomDialogBox() {

    var showAddDialog by remember { mutableStateOf(false) }
    var showUpdateDialog by remember { mutableStateOf(false) }

    var selectedIndex by remember { mutableIntStateOf(-1) }

    var name by remember { mutableStateOf("") }
    var studentClass by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    val studentList = remember { mutableStateListOf<ListData>() }

    Box(modifier = Modifier.fillMaxSize()) {

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            itemsIndexed(studentList) { index, student ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .combinedClickable(
                            onClick = {},
                            onLongClick = {
                                selectedIndex = index
                                name = student.name
                                studentClass = student.studentClass
                                email = student.email
                                showUpdateDialog = true
                            }
                        )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Name: ${student.name}")
                        Text("Class: ${student.studentClass}")
                        Text("Email: ${student.email}")
                    }
                }
            }
        }

        Button(
            onClick = {
                name = ""
                studentClass = ""
                email = ""
                showAddDialog = true
            },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = "Add")
        }
    }

    if (showAddDialog) {
        StudentDialog(
            title = "Add Student",
            name = name,
            studentClass = studentClass,
            email = email,
            onNameChange = { name = it },
            onClassChange = { studentClass = it },
            onEmailChange = { email = it },
            onDismiss = { showAddDialog = false },
            onSave = {
                studentList.add(ListData(name, studentClass, email))
                showAddDialog = false
            }
        )
    }

    if (showUpdateDialog) {
        StudentDialog(
            title = "Update Student",
            name = name,
            studentClass = studentClass,
            email = email,
            onNameChange = { name = it },
            onClassChange = { studentClass = it },
            onEmailChange = { email = it },
            onDismiss = { showUpdateDialog = false },
            onSave = {
                studentList[selectedIndex] =
                    ListData(name, studentClass, email)
                showUpdateDialog = false
            },
            onDelete = {
                studentList.removeAt(selectedIndex)
                showUpdateDialog = false
            }
        )
    }
}
