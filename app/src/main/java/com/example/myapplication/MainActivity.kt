package com.example.myapplication


import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etInput: EditText
    private lateinit var btnProcess: Button
    private lateinit var tvOutput: TextView

    // Экземпляр класса с функциями (все функции — в одном классе)
    private val processor = DataProcessor()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etInput = findViewById(R.id.etInput)
        btnProcess = findViewById(R.id.btnProcess)
        tvOutput = findViewById(R.id.tvOutput)

        btnProcess.setOnClickListener {
            // 1) Сгенерируем входные данные (вариант 2 — использовать генератор случайных чисел)
            val size = 12 // например, 12 элементов (можно изменить)
            val numbers = processor.generateRandomList(size, -50, 50)

            // 2) Покажем их в EditText (пользователь может отредактировать, если захочет)
            etInput.setText(processor.listToString(numbers))

            // 3) Выполним анализ (сумма отрицательных и количество положительных)
            val (sumNeg, countPos) = processor.analyze(numbers)

            // 4) Выведем результат
            val resultText = buildString {
                append("Сгенерированный список ($size):\n")
                append(processor.listToString(numbers))
                append("\n\n")
                append("Сумма всех отрицательных элементов: $sumNeg\n")
                append("Количество положительных элементов: $countPos")
            }

            tvOutput.text = resultText
        }
    }
}
