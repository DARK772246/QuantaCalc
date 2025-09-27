package com.salmankhan.quantacalc

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import com.salmankhan.quantacalc.databinding.ActivityMainBinding
import org.mariuszgromada.math.mxparser.Expression

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var isBracketOpen = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    fun onButtonClick(view: View) {
        if (view is Button) {
            val buttonText = view.text.toString()
            val expressionText = binding.textExpression.text.toString()

            when (buttonText) {
                "C" -> {
                    binding.textExpression.text = ""
                    binding.textResult.text = "0"
                }
                "DEL" -> {
                    if (expressionText.isNotEmpty()) {
                        binding.textExpression.text = expressionText.substring(0, expressionText.length - 1)
                    }
                }
                "( )" -> {
                    binding.textExpression.append(if (isBracketOpen) ")" else "(")
                    isBracketOpen = !isBracketOpen
                }
                "=" -> {
                    calculateResult()
                }
                else -> {
                    binding.textExpression.append(buttonText)
                }
            }
        }
    }

    private fun calculateResult() {
        try {
            val expressionText = binding.textExpression.text.toString()
                .replace('×', '*')
                .replace('÷', '/')

            val expression = Expression(expressionText)
            val result = expression.calculate()

            if (result.isNaN()) {
                binding.textResult.text = "Error"
            } else {
                // Result ko saaf format mein dikhayein
                if (result == result.toLong().toDouble()) {
                    binding.textResult.text = result.toLong().toString()
                } else {
                    binding.textResult.text = result.toString()
                }
            }
        } catch (e: Exception) {
            binding.textResult.text = "Error"
        }
    }
}