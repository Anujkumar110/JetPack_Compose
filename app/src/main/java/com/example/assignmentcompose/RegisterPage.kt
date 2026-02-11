package com.example.assignmentcompose

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class RegisterPage : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            RegisterScreen()
        }
    }
}


@Preview(showSystemUi = true)
@Composable
fun RegisterScreen() {

    val context = LocalContext.current

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState(),
        ),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        Image(painter = painterResource(R.drawable.login_icon), contentDescription = null,
            modifier = Modifier
                .width(120.dp)
                .height(120.dp)
        )

        Text("Register Screen", fontSize = 25.sp)
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            value = email,
            onValueChange = {email = it},
            modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp),
            placeholder={
                Text("Enter email")
            },
            singleLine = true
        )

        Spacer(Modifier.height(10.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {password = it},
            modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp),
            placeholder={
                Text("Enter Password")
            },
            singleLine = true
        )

        Spacer(Modifier.height(10.dp))

        OutlinedTextField(
            value = confirmPassword,
            onValueChange = {confirmPassword = it},
            modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp),
            placeholder={
                Text("Re-Enter Password")
            },
            singleLine = true
        )

        Spacer(Modifier.height(10.dp))

        Button(
            onClick = {
                if (email.isBlank()) {
                    Toast.makeText(context, "Enter email", Toast.LENGTH_SHORT).show()
                }
                else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    Toast.makeText(context, "Enter valid email", Toast.LENGTH_SHORT).show()
                }
                else if (password.isBlank()) {
                    Toast.makeText(context, "Enter Password", Toast.LENGTH_SHORT).show()
                }
                else if (password.length < 6) {
                    Toast.makeText(context, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show()
                }
                else if (confirmPassword != password) {
                    Toast.makeText(context, "Password Mismatch", Toast.LENGTH_SHORT).show()
                }
                else {
                    context.startActivity(
                        Intent(context, LoginPage::class.java)
                    )
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp).padding(start = 10.dp, end = 10.dp),
            shape = RoundedCornerShape(7.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.purple_200)
            )
        ) {
            Text("Register",
                color = colorResource(R.color.black))
        }

        Spacer(Modifier.height(100.dp))

        Row {
            Text("Already have a account ? ")

            Text(
                text = "Login",
                color = colorResource(R.color.purple_200),
                modifier = Modifier.clickable {
                    context.startActivity(
                        Intent(context, LoginPage::class.java)
                    )
                }
            )
        }
    }
}
