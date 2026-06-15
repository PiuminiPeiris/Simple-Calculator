package com.piumini.simplecalculatorcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        /*meka use kale setContentView(R.layout.activity_main)
        venuvata jet pack vala use karanne meka

        setContent -> Compose UI eka screen ekata define karanava
        MaterialTheme -> app ekata Material design theme eka wrap karanava
        Surface -> full screen container eka
        CalculaterScreen() -> hadapu calculator UI function eka call karanava
        */
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    CalculaterScreen()
                }
            }
        }
    }
}

@Composable //Ui hadana funtion annotation eka(*Annotation Doc eka balanna)
@Preview //me annotation eka dammama Android Studio Preview panel use karanna puluvan
fun CalculaterScreen() {
    var display by remember { mutableStateOf("0") }
    var firstNumber by remember { mutableStateOf<Double?>(null) }
    var operator by remember { mutableStateOf("") }
    var isNewNumber by remember { mutableStateOf(true) }

    //result eka cal karana method eka
    fun calculateResult() {
        val secondNumber = display.toDoubleOrNull()
        val first = firstNumber

        //operator define
        if (first != null && secondNumber != null) {
            val answer = when (operator) {
                "+" -> first + secondNumber
                "-" -> first - secondNumber
                "*" -> first * secondNumber
                "/" -> {
                    if (secondNumber == 0.0) {
                        display = "Error"
                        return
                    } else {
                        first / secondNumber
                    }
                }

                else -> secondNumber
            }

            display = if (answer % 1.0 == 0.0) {
                answer.toInt().toString()
            } else {
                answer.toString()
            }

            firstNumber = null
            operator = ""
            isNewNumber = true
        }
    }

    fun onButtonClick(value: String) {
        when (value) {
            "clr" -> {
                display = "0"
                firstNumber = null
                operator = ""
                isNewNumber = true
            }

            "DEL" -> {
                display = if (display.length > 1) {
                    display.dropLast(1)
                } else {
                    "0"
                }
            }

            "%" -> {
                val number = display.toDoubleOrNull()
                if (number != null) {
                    val percent = number / 100
                    display = percent.toString()
                }
            }

            "+", "-", "*", "/" -> {
                firstNumber = display.toDoubleOrNull()
                operator = value
                isNewNumber = true
            }

            "=" -> {
                calculateResult()
            }

            "." -> {
                if (!display.contains(".")) {
                    display += "."
                }
            }

            else -> {
                display = if (isNewNumber || display == "0" || display == "Error") {
                    value
                } else {
                    display + value
                }
                isNewNumber = false
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF6D7FF))
            .padding(18.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = Color(0xFFFAFAFA),
                    shape = RoundedCornerShape(32.dp)
                )
                .padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp)
                    .shadow(
                        elevation = 12.dp,
                        shape = RoundedCornerShape(35.dp)
                    )
                    .background(
                        color = Color(0xFFEFF7F7),
                        shape = RoundedCornerShape(35.dp)
                    )
                    .padding(horizontal = 24.dp),
                contentAlignment = Alignment.CenterEnd
            ) {
                Text(
                    text = display,
                    fontSize = 42.sp,
                    color = Color(0xFF777777),
                    textAlign = TextAlign.End,
                    maxLines = 1
                )
            }

            Spacer(modifier = Modifier.height(36.dp))

            CalculatorRow(listOf("clr", "DEL", "%", "/"), ::onButtonClick)
            CalculatorRow(listOf("7", "8", "9", "*"), ::onButtonClick)
            CalculatorRow(listOf("4", "5", "6", "-"), ::onButtonClick)
            CalculatorRow(listOf("1", "2", "3", "+"), ::onButtonClick)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                CalculatorButton(text = ".", onClick = { onButtonClick(".") })
                CalculatorButton(text = "0", onClick = { onButtonClick("0") })

                Button(
                    onClick = { onButtonClick("=") },
                    modifier = Modifier
                        .weight(2f)
                        .height(60.dp)
                        .padding(horizontal = 8.dp)
                        .shadow(
                            elevation = 8.dp,
                            shape = RoundedCornerShape(30.dp)
                        ),
                    shape = RoundedCornerShape(30.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE3A6CD),
                        contentColor = Color.Black
                    )
                ) {
                    Text(
                        text = "=",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}