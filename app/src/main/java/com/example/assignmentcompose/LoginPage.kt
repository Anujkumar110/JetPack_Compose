package com.example.assignmentcompose

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.clickable
import androidx.compose.ui.text.style.TextAlign


class LoginPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginScreen()
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun LoginScreen(){
    val context = LocalContext.current
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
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

        Text("Login Screen", fontSize = 25.sp)
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            value = email,
            onValueChange = {email = it},
            modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp),
            placeholder={
                Text("Enter Name")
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

        Text("Forgot Password",
            textAlign = TextAlign.End,
            color = colorResource(R.color.purple_200),
            modifier = Modifier.fillMaxWidth().padding(end = 10.dp).clickable {
                context.startActivity(
                    Intent( context, ForgotPage::class.java)
                )
            }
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
                else {
                    Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()
                }

            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .padding(start = 10.dp, end = 10.dp),
            shape = RoundedCornerShape(7.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.purple_200)
            )
        ) {
            Text("Login", color = colorResource(R.color.black))
        }


        Spacer(Modifier.height(20.dp))

        Row {
            Text("Don't have an account ? ")

            Text(
                text = "Register",
                color = colorResource(R.color.purple_200),
                modifier = Modifier.clickable {
                    context.startActivity(
                        Intent(context, RegisterPage::class.java)
                    )
                }
            )
        }
    }
}