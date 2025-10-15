package com.example.myapplication


import kotlin.random.Random

class DataProcessor {


    fun generateRandomList(size: Int, minValue: Int = -50, maxValue: Int = 50): List<Int> {
        require(size >= 0) { "size must be non-negative" }
        return List(size) { Random.nextInt(minValue, maxValue + 1) }
    }


    fun sumOfNegatives(list: List<Int>): Int {
        return list.filter { it < 0 }.sumOf { it }
    }


    fun countPositive(list: List<Int>): Int {
        return list.count { it > 0 }
    }

    fun analyze(list: List<Int>): Pair<Int, Int> {
        val sumNeg = sumOfNegatives(list)
        val countPos = countPositive(list)
        return Pair(sumNeg, countPos)
    }


    fun listToString(list: List<Int>): String {
        return list.joinToString(separator = ", ")
    }
}
