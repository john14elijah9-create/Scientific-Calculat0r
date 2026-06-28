package com.example.scientificcalculat0r

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.mariuszgromada.math.mxparser.Expression
import org.mariuszgromada.math.mxparser.mXparser
import java.util.Locale

class CalculatorViewModel : ViewModel() {

    init {
        mXparser.setDegreesMode()
    }

    private val _calculatorDisplay = MutableStateFlow("")
    val calculatorDisplay = _calculatorDisplay.asStateFlow()

    private val _resultDisplay = MutableStateFlow("")
    val resultDisplay = _resultDisplay.asStateFlow()

    fun onButtonClick(input: String) {
        when (input) {
            "AC" -> {
                _calculatorDisplay.value = ""
                _resultDisplay.value = ""
            }
            "DEL" -> {
                val current = _calculatorDisplay.value
                if (current.isNotEmpty()) {
                    _calculatorDisplay.value = current.dropLast(1)
                }
            }
            "=" -> {
                calculateResult()
            }
            "sin", "cos", "tan", "sinh", "cosh", "tanh", "log", "ln", "sqrt", "avg", "var", "std", "sum", "det" -> {
                _calculatorDisplay.value += "$input("
            }
            "tr" -> {
                _calculatorDisplay.value += "transpose("
            }
            "nCr", "nPr" -> {
                _calculatorDisplay.value += "$input("
            }
            "inv" -> {
                _calculatorDisplay.value += "1/("
            }
            "pi" -> _calculatorDisplay.value += "pi"
            "e" -> _calculatorDisplay.value += "e"
            "!" -> _calculatorDisplay.value += "!"
            "^" -> _calculatorDisplay.value += "^"
            else -> {
                _calculatorDisplay.value += input
            }
        }
    }

    private fun calculateResult() {
        val expressionString = _calculatorDisplay.value
            .replace("x", "*")
            .replace("÷", "/")
        
        if (expressionString.isEmpty()) return

        try {
            val expression = Expression(expressionString)
            val result = expression.calculate()

            if (result.isNaN()) {
                _resultDisplay.value = "Error"
            } else {
                val resultString = if (result == result.toLong().toDouble()) {
                    result.toLong().toString()
                } else {
                    // Using Locale.US to avoid decimal separator issues (e.g. comma in some locales)
                    String.format(Locale.US, "%.8g", result).trimEnd('0').trimEnd('.')
                }
                _resultDisplay.value = resultString
            }
        } catch (ignored: Exception) {
            _resultDisplay.value = "Error"
        }
    }
}
