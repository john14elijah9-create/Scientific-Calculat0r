package com.example.scientificcalculat0r

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.scientificcalculat0r.ui.theme.ScientificCalculat0rTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ScientificCalculat0rTheme {
                CalculatorScreen()
            }
        }
    }
}

@Composable
fun CalculatorScreen(viewModel: CalculatorViewModel = viewModel()) {
    val displayState by viewModel.calculatorDisplay.collectAsState()
    val resultState by viewModel.resultDisplay.collectAsState()
    var isScientificMode by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
            .padding(16.dp)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // App Title
        Text(
            text = "Scientific Calculat0r",
            style = MaterialTheme.typography.titleLarge,
            color = Color(0xFF81C784),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Display Area
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = displayState,
                style = MaterialTheme.typography.headlineMedium,
                color = Color.LightGray,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth(),
                maxLines = 3
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = resultState,
                style = MaterialTheme.typography.displayMedium,
                color = Color.White,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth(),
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Mode Toggle
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        ) {
            TextButton(onClick = { isScientificMode = !isScientificMode }) {
                Text(
                    text = if (isScientificMode) "Basic Mode" else "Scientific Mode",
                    color = Color(0xFF81C784)
                )
            }
        }

        val buttons = if (isScientificMode) {
            listOf(
                "sin", "cos", "tan", "inv", "sqrt",
                "sinh", "cosh", "tanh", "log", "ln",
                "nCr", "nPr", "!", "^", "pi",
                "avg", "var", "std", "sum", "e",
                "det", "tr", "[", "]", ";",
                ",", "AC", "7", "8", "9",
                "(", ")", "4", "5", "6",
                "*", "/", "1", "2", "3",
                "+", "-", "0", ".", "DEL",
                "="
            )
        } else {
            listOf(
                "AC", "DEL", "(", ")",
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+"
            )
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(if (isScientificMode) 5 else 4),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(2f)
        ) {
            items(buttons) { button ->
                CalculatorButton(
                    text = button,
                    onClick = { viewModel.onButtonClick(button) },
                    color = getButtonColor(button),
                    fontSize = if (isScientificMode) 14.sp else 18.sp
                )
            }
        }
    }
}

@Composable
fun CalculatorButton(
    text: String,
    onClick: () -> Unit,
    color: Color,
    fontSize: androidx.compose.ui.unit.TextUnit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .aspectRatio(1.0f)
            .fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(containerColor = color),
        contentPadding = PaddingValues(0.dp)
    ) {
        Text(
            text = text,
            fontSize = fontSize,
            fontWeight = FontWeight.Medium,
            color = Color.White
        )
    }
}

fun getButtonColor(text: String): Color {
    return when (text) {
        "AC", "DEL" -> Color(0xFFC62828)
        "=" -> Color(0xFF2E7D32)
        "+", "-", "*", "/" -> Color(0xFFEF6C00)
        "(", ")" -> Color(0xFF455A64)
        "sin", "cos", "tan", "sinh", "cosh", "tanh", "log", "ln", "sqrt", "avg", "var", "std", "sum", "nCr", "nPr", "det", "tr" -> Color(0xFF1565C0)
        else -> Color(0xFF263238)
    }
}
