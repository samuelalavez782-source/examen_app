package com.example.examen_app.ui.screen.pages

import android.util.Patterns
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.examen_app.R
import com.example.examen_app.ui.Screen
import com.example.examen_app.ui.theme.*

@Composable
fun LoginScreen(navController: NavController) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var passwordVisible by rememberSaveable { mutableStateOf(false) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }

    fun validateFields(): Boolean {
        emailError = if (email.isBlank()) "El email es requerido." else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) "Formato de correo inválido." else null
        passwordError = if (password.isBlank()) "La contraseña es requerida." else null
        return emailError == null && passwordError == null
    }

    Scaffold(
        containerColor = WhiteBackground
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "Login",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = BlackTextColor
            )
            Text(
                text = "Welcome back!",
                fontSize = 18.sp,
                color = GreyText
            )

            Spacer(modifier = Modifier.height(48.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it; emailError = null },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth(),
                isError = emailError != null,
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = BluePrimary,
                    unfocusedBorderColor = GreyBorder,
                    errorBorderColor = RedError
                )
            )
            ErrorText(error = emailError)

            OutlinedTextField(
                value = password,
                onValueChange = { password = it; passwordError = null },
                label = { Text("Password") },
                modifier = Modifier.fillMaxWidth(),
                isError = passwordError != null,
                singleLine = true,
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                trailingIcon = {
                    val image = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                    val description = if (passwordVisible) "Hide password" else "Show password"
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(imageVector = image, description)
                    }
                },
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = BluePrimary,
                    unfocusedBorderColor = GreyBorder,
                    errorBorderColor = RedError
                )
            )
            ErrorText(error = passwordError)

            TextButton(
                onClick = { /* Lógica para olvidar contraseña */ },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("Forgot Password?", color = BluePrimary)
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = {
                    if (validateFields()) {
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BluePrimary)
            ) {
                Text("Login", fontSize = 16.sp)
            }


            TextButton(onClick = {

                navController.navigate(Screen.SignupScreen.route)
            }) {
                Text(
                    buildAnnotatedString {
                        append("Don't have an account? ")
                        withStyle(style = SpanStyle(color = BluePrimary, fontWeight = FontWeight.Bold)) {
                            append("Signup")
                        }
                    },
                    color = GreyText,
                    fontSize = 14.sp
                )
            }


            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Divider(modifier = Modifier.weight(1f), color = GreyBorder)
                Text(
                    "Or",
                    modifier = Modifier.padding(horizontal = 8.dp),
                    color = GreyText
                )
                Divider(modifier = Modifier.weight(1f), color = GreyBorder)
            }

            Spacer(modifier = Modifier.height(16.dp))


            SocialLoginButton(
                text = "Login with Facebook",
                iconResId = R.drawable.facebook_icono,
                onClick = { /* Lógica para login con Facebook */ }
            )
            Spacer(modifier = Modifier.height(8.dp))
            SocialLoginButton(
                text = "Login with Google",
                iconResId = R.drawable.google_icono,
                onClick = { /* Lógica para login con Google */ }
            )
        }
    }
}

@Composable
fun SocialLoginButton(
    text: String,
    iconResId: Int,
    onClick: () -> Unit,
    containerColor: Color = Color.White,
) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, GreyBorder),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = containerColor
        )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = iconResId),
                contentDescription = "$text icon",
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = text,
                color = BlackTextColor
            )
        }
    }
}



@Preview(showBackground = true, widthDp = 360, heightDp = 780)
@Composable
fun LoginScreenPreview() {
    Examen_appTheme {
        LoginScreen(navController = rememberNavController())
    }
}

