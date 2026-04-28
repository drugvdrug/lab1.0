package com.example.myfirstapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Находим элементы интерфейса по их ID
        val myButton: MaterialButton = findViewById(R.id.myButton)
        val myTextView: TextView = findViewById(R.id.textView)

        // Устанавливаем обработчик нажатия на кнопку (Задание 7)
        myButton.setOnClickListener {
            myTextView.text = "Button clicked!"
        }

        // Примеры для демонстрации работы функций Kotlin (Задания 4 и 5)
        demonstrateKotlinBasics()
    }

    // Задание 4: Функция sum
    private fun sum(a: Int, b: Int): Int {
        return a + b
    }

    // Демонстрация работы всех изученных конструкций
    private fun demonstrateKotlinBasics() {
        // Переменные val и var
        val appName = "MyFirstApp"  // неизменяемая
        var counter = 0              // изменяемая
        counter = 1

        // Использование функции sum
        val result = sum(10, 20)
        println("Сумма 10 и 20 = $result")

        // Условный оператор when
        val number = 2
        val numberText = when (number) {
            1 -> "Один"
            2 -> "Два"
            else -> "Много"
        }
        println("Число: $numberText")

        // Цикл for
        for (i in 1..5) {
            println("Итерация цикла: $i")
        }

        // Задание 5: Работа с классом Person
        val person1 = Person("Дмитрий", 21)
        val person2 = Person("Игорь", 30)

        person1.introduce()  // Выведет: Меня зовут Анна, мне 25 лет.
        person2.introduce()  // Выведет: Меня зовут Иван, мне 30 лет.
    }
}