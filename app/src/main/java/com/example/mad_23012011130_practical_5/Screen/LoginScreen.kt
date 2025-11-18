package com.example.mad_23012011130_practical_5.Screen

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import com.example.mad_23012011130_practical_5.R
import com.example.mad_23012011130_practical_5.Screen.Components.CustomButton
import com.example.mad_23012011130_practical_5.Screen.Components.FormField
import com.example.mad_23012011130_practical_5.ui.theme.MAD_23012011130_Practical5Theme
import com.example.mad_23012011130_practical_5.ui.theme.Purple40

@Composable
fun LoginScreen(navController: NavController){
    Scaffold(modifier = Modifier.fillMaxSize()) {
            innerPadding->
        Box(modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)) {
            LoginUI(navController=navController)
        }
    }
}
fun navigater(navController: NavController){
    navController.navigate("register"){
        popUpTo("login"){
            inclusive=true
        }
    }
}
@Composable
fun LoginUI(navController: NavController?=null){
    var email: String by remember { mutableStateOf("") }
    var password: String by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(5.dp)){
        Spacer(modifier = Modifier.height(20.dp))
        Image(
            painter = painterResource(id = R.drawable.guni_pink_logo),
            contentDescription = "GUNI Pink Logo",
            modifier = Modifier
                .height(150.dp)
                .align(Alignment.CenterHorizontally),
            contentScale = ContentScale.Fit
        )
        Card(modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(5.dp),
            colors = CardDefaults.cardColors(containerColor = Color(223,235,255))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Spacer(modifier = Modifier.height(40.dp))

                // Email Row
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Email",
                        modifier = Modifier.width(100.dp) // fixed width for label
                    )
                    FormField(
                        label = "Email",
                        textState = email,
                        onTextChange = { email = it },
                        isNumeric = false
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Password Row
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Password",
                        modifier = Modifier.width(100.dp) // fixed width for label
                    )
                    FormField(
                        label = "password",
                        textState = password,
                        onTextChange = {password = it},
                        isPassword = true
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Forgot Password?",
                    modifier = Modifier.align(Alignment.End)
                )
                Spacer(modifier = Modifier.height(16.dp))

                CustomButton(
                    label = "Login",
                    onClick = {},
                    backgroundColor = Purple40
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Don't have an account? ")
            TextButton(
                onClick = {
                    if (navController != null) {
                        navigater(navController)
                    }
                },
                modifier = Modifier.padding(start = 4.dp)
            ) {
                Text(
                    text = "SIGNUP",
                    color = colorResource(R.color.pink)
                )
            }
        }

    }

}

@Preview(showSystemUi =true)
@Composable
fun LoginScreen() {
    MAD_23012011130_Practical5Theme {
        LoginUI()
    }
}
