package com.example.bankaccountingproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bankaccountingproject.model.AccountType
import com.example.bankaccountingproject.ui.theme.BankAccountingProjectTheme
import com.example.bankaccountingproject.ui.theme.CheckingScreen
import com.example.bankaccountingproject.ui.theme.CreditScreen
import com.example.bankaccountingproject.ui.theme.DebitScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BankAccountingProjectTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LoginScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

// LOGIN UI
@Composable
fun LoginScreen (modifier: Modifier = Modifier) {

    var accountType by remember { mutableStateOf<AccountType?>(null) }

    when (accountType) {
        AccountType.DEBIT -> DebitScreen(onBack = { accountType = null })
        AccountType.CREDIT -> CreditScreen(onBack = { accountType = null })
        AccountType.CHECKING -> CheckingScreen(onBack = { accountType = null })
        null -> {

            Box(
                modifier = Modifier.fillMaxSize(),
            ) {

                //BACKGROUND IMAGE
                Image(
                    painter = painterResource(id = R.drawable.fintrack_bg),
                    contentDescription = "login Background Image",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                Column(
                    modifier = modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {

                    Spacer(modifier = Modifier.height(250.dp))

                    Column (
                        modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxSize()
                            .statusBarsPadding()
                            .navigationBarsPadding()
                            .clip(RoundedCornerShape(28.dp))
                            // 1. Semi-transparent white glass background
                            .background(Color.White.copy(alpha = 0.08f))
                            // 2. Glass edge highlight border
                            .border(
                                width = 1.dp,
                                color = Color.White.copy(alpha = 0.3f),
                                shape = RoundedCornerShape(28.dp)
                            )
                            .padding(24.dp)


                    ) {


                        Text(
                            text = "Login",
                            color = Color.White,
                            fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                            fontSize = 36.sp,

                        )
                        Text(
                            text = "Welcome back",
                            color = Color.White,
                            fontFamily = FontFamily(Font(R.font.inter_italic)),
                            fontSize = 14.sp
                        )

                        Spacer(modifier = Modifier.height(40.dp))

                        TextField(
                            placeholder = {Text("Enter your email")},
                            value = "",
                            onValueChange = {},
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            )
                        Spacer(modifier = Modifier.height(12.dp))

                        TextField(
                            placeholder = {Text("Enter your password")},
                            value = "",
                            onValueChange = {},
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                        )
                        Spacer(modifier = Modifier.height(30.dp))



                            AccountButton("Login") { accountType = AccountType.DEBIT }


                        Spacer(modifier = Modifier.height(12.dp))

                        SmoothHoverText(
                            text = "Forgot password?",
                            onClick = {
                                // Handle forgot password click
                            }
                        )

                        SmoothHoverText(
                            text = "Don't have an account? Signup",
                            onClick = {
                                // Handle signup click
                            }
                        )





                    }
                }
            }
        }
    }
}

//BUTTON FUNCTION
@Composable
fun AccountButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF005BFF),
            contentColor = Color.White
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 6.dp,
            pressedElevation = 2.dp
        )
    ) {
        Text(text)
    }
}


//HOVER TEXT FUNCTION
@Composable
fun SmoothHoverText(text: String, onClick: () -> Unit) {
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()
    val isPressed by interactionSource.collectIsPressedAsState()

    val textColor by animateColorAsState(
        targetValue = when {
            isPressed -> Color(0xFF60A5FA)
            isHovered -> Color(0xFF60A5FA)
            else -> Color.White
        },
        label = "TextColorAnimation"
    )
    Text(
        text = text,
        color = textColor,
        modifier = Modifier.clickable(
            interactionSource = interactionSource,
            indication = null,
            onClick = onClick
        )
    )
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    BankAccountingProjectTheme {
        LoginScreen()
    }
}
