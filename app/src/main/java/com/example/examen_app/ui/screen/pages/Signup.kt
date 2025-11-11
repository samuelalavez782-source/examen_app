package com.example.examen_app.ui.screen.pages

import android.util.Patterns
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.examen_app.R
import com.example.examen_app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignupScreen(navController: NavController) {
    var username by rememberSaveable { mutableStateOf("") }
    var fullName by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }
    var passwordVisible by rememberSaveable { mutableStateOf(false) }
    var confirmPasswordVisible by rememberSaveable { mutableStateOf(false) }
    var usernameError by remember { mutableStateOf<String?>(null) }
    var fullNameError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    var confirmPasswordError by remember { mutableStateOf<String?>(null) }
    val usernameRegex = Regex("^[a-zA-Z]+\$")

    fun validateFields(): Boolean {
        usernameError = when {
            username.isBlank() -> "El nombre de usuario es requerido."
            !username.matches(usernameRegex) -> "El nombre de usuario solo puede contener letras."
            else -> null
        }
        fullNameError = if (fullName.isBlank()) "El nombre completo es requerido." else null
        emailError = if (email.isBlank()) "El email es requerido." else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) "Formato de correo inválido." else null
        passwordError = if (password.isBlank()) "La contraseña es requerida." else null
        confirmPasswordError = if (confirmPassword.isBlank()) "La confirmación es requerida." else if (password != confirmPassword) "Las contraseñas no coinciden." else null
        return usernameError == null && fullNameError == null && emailError == null && passwordError == null && confirmPasswordError == null
    }

    Scaffold(
        containerColor = WhiteBackground,
        topBar = {
            TopAppBar(
                title = { Text("Regresar") },
                navigationIcon = {
                    IconButton(onClick = {
                        navController.navigateUp()
                    }) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Regresar",
                            tint = BluePrimary // Cambia el color del icono a azul
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = WhiteBackground)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Create your account\nSignup",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = BlackTextColor,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))
            OutlinedTextField(
                value = username,
                onValueChange = {
                    username = it
                    usernameError = if (it.isNotBlank() && !it.matches(usernameRegex)) {
                        "Solo se permiten letras."
                    } else {
                        null
                    }
                },
                label = { Text("Username") },
                modifier = Modifier.fillMaxWidth(),
                isError = usernameError != null,
                singleLine = true,
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = BluePrimary,
                    unfocusedBorderColor = GreyBorder,
                    errorBorderColor = RedError
                )
            )
            ErrorText(error = usernameError)

            OutlinedTextField(
                value = fullName,
                onValueChange = { fullName = it; fullNameError = null },
                label = { Text("Full Name") },
                modifier = Modifier.fillMaxWidth(),
                isError = fullNameError != null,
                singleLine = true,
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = BluePrimary,
                    unfocusedBorderColor = GreyBorder,
                    errorBorderColor = RedError
                )
            )
            ErrorText(error = fullNameError)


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
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(imageVector = image, contentDescription = "Toggle password visibility")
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

            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it; confirmPasswordError = null },
                label = { Text("Confirm Password") },
                modifier = Modifier.fillMaxWidth(),
                isError = confirmPasswordError != null,
                singleLine = true,
                visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                trailingIcon = {
                    val image = if (confirmPasswordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                    IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                        Icon(imageVector = image, contentDescription = "Toggle password visibility")
                    }
                },
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = BluePrimary,
                    unfocusedBorderColor = GreyBorder,
                    errorBorderColor = RedError
                )
            )
            ErrorText(error = confirmPasswordError)

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { validateFields() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BluePrimary)
            ) {
                Text("Signup", fontSize = 16.sp)
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Divider(modifier = Modifier.weight(1f), color = GreyBorder)
                Text("Or", modifier = Modifier.padding(horizontal = 8.dp), color = GreyText)
                Divider(modifier = Modifier.weight(1f), color = GreyBorder)
            }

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

            Spacer(modifier = Modifier.height(16.dp))
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                LoginRedirectText(navController = navController)
            }
        }
    }
}

@Composable
fun ErrorText(error: String?) {
    if (error != null) {
        Text(
            text = error,
            color = RedError,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 4.dp, top = 2.dp),
            textAlign = TextAlign.Start
        )
    } else {
        Spacer(modifier = Modifier.height(18.dp))
    }
}

@Composable
fun SocialLoginButton(text: String, iconResId: Int, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = BlackTextColor
        ),
        border = BorderStroke(1.dp, GreyBorder),
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = iconResId),
                contentDescription = null,
                modifier = Modifier
                    .size(24.dp)
                    .align(Alignment.CenterStart)
            )
            Text(
                text = text,
                fontSize = 16.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun LoginRedirectText(navController: NavController) {
    val annotatedString = buildAnnotatedString {
        append("Already have an account? ")
        pushStringAnnotation(
            tag = "LOGIN",
            annotation = "login_route"
        )
        withStyle(
            style = SpanStyle(
                color = BluePrimary,
                fontWeight = FontWeight.Bold
            )
        ) {
            append("Login")
        }
        pop()
    }

    ClickableText(
        text = annotatedString,
        onClick = { offset ->
            annotatedString.getStringAnnotations(tag = "LOGIN", start = offset, end = offset)
                .firstOrNull()?.let {
                    navController.navigate("login")
                }
        },
        modifier = Modifier.padding(top = 16.dp)
    )
}

@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun SignupScreenPreview() {
    Examen_appTheme {
        SignupScreen(navController = rememberNavController())
    }
}


