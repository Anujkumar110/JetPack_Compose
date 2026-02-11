package com.example.assignmentcompose

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class EnterOTP : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OTPScreen()
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun OTPScreen() {

    val context = LocalContext.current

    var otpValue by remember { mutableStateOf("") }
    var otpError by remember { mutableStateOf("") }

    val maxLength = 4

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(R.drawable.login_icon),
            contentDescription = null,
            modifier = Modifier
                .width(120.dp)
                .height(120.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text("Enter OTP", fontSize = 25.sp)

        Spacer(modifier = Modifier.height(20.dp))

        BasicTextField(
            value = otpValue,
            onValueChange = {
                if (it.length <= maxLength && it.all { ch -> ch.isDigit() }) {
                    otpValue = it
                    otpError = ""
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            decorationBox = { innerTextField ->

                Row(horizontalArrangement = Arrangement.Center) {

                    repeat(maxLength) { index ->

                        val char =
                            if (index < otpValue.length) otpValue[index].toString() else ""

                        val isFocused = index == otpValue.length

                        Text(
                            modifier = Modifier
                                .width(40.dp)
                                .border(
                                    1.dp,
                                    if (otpError.isNotEmpty()) Color.Red
                                    else if (isFocused) Color.Blue
                                    else Color.LightGray,
                                    RoundedCornerShape(8.dp)
                                )
                                .padding(6.dp),
                            text = char,
                            textAlign = TextAlign.Center,
                            fontSize = 20.sp
                        )

                        Spacer(modifier = Modifier.width(8.dp))
                    }
                }
            }
        )

        if (otpError.isNotEmpty()) {
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = otpError, color = Color.Red, fontSize = 12.sp)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                if (otpValue.length < 4) {
                    otpError = "Please enter complete OTP"
                } else if (otpValue != "1234"){
                    otpError = "Invalid OTP"
                }
                else {
                    otpError = ""
                    context.startActivity(Intent(context, LoginPage::class.java))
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
            Text("Verify", color = colorResource(R.color.black))
        }
    }
}