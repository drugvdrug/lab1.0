package com.example.myfirstapp


class Person(val name: String, var age: Int) {


    fun introduce() {
        println("Меня зовут $name, мне $age лет.")
    }


    fun haveBirthday() {
        age++
        println("У $name день рождения! Теперь мне $age лет.")
    }
}