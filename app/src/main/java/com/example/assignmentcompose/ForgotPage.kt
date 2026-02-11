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


class ForgotPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ForgotScreen()
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun ForgotScreen(){
    val context = LocalContext.current
    var enterEmail by remember { mutableStateOf("") }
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

        Text("Forgot Password", fontSize = 25.sp)
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            value = enterEmail,
            onValueChange = {enterEmail = it},
            modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp),
            placeholder={
                Text("Enter Email")
            },
            singleLine = true
        )
        Spacer(Modifier.height(10.dp))

        Button(
            onClick = {

                if (enterEmail.isBlank()) {
                    Toast.makeText(context, "Enter email", Toast.LENGTH_SHORT).show()
                }
                else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(enterEmail).matches()) {
                    Toast.makeText(context, "Enter valid email", Toast.LENGTH_SHORT).show()
                }
                else {
                    context.startActivity(
                        Intent(context, EnterOTP::class.java)
                    )
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp).padding(start = 10.dp, end = 10.dp),
            shape = RoundedCornerShape(7.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.purple_200)
            )
        ) {
            Text("Get OTP",
                color = colorResource(R.color.black))
        }
    }
}