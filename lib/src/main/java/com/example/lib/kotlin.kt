    package com.example.lib

    import java.util.Scanner
    import kotlin.math.max


    /* Opgave 1
    A person is elligible to vote if his/her age is greater than or equal to 18.
    Define a method to find out if he/she is elligible to vote.
    Let the user input their age. Get inspiration in the terminal output below:
    */

    fun main() {


        println("Opgave 1")
        println("Enter your age:")
        // her bruges readln().toInt() til at læse i terminalen og ser efter tal
        val age = readln().toInt()

        if (age >= 18) {
            println("You can vote")
        } else {
            println("You can't vote")
        }


        /* Opgave 2
    Define two functions to print the maximum and the minimum number
    respectively among three numbers
    */

        println("Opgave 2")
        println("1 number")
        val nr1 = readln().toInt()
        println("2 number")
        val nr2 = readln().toInt()
        println("3 number")
        val nr3 = readln().toInt()


        fun MAXIMUM(a: Int, b: Int, c: Int) {
            val max: Int = maxOf(a, b, c);
            println("The max number is $max")


        }
        MAXIMUM(nr1, nr2, nr3)


        fun MINIMUM(a: Int, b: Int, c: Int) {
            val min: Int = minOf(a, b, c);
            println("The Minimum number is $min")
        }

        MINIMUM(nr1, nr2, nr3)


        /* Opgave 3
        Write a Kotlin function named calculateAverage
        that takes in a list of numbers and returns their average.
        */


        println("Opgave 3")
        val numberlist: List<Int> = listOf(23, 234, 654, 678, 432)

        fun calculateAverage() {

            var sum = 0

            numberlist.forEach { number ->

                sum = sum + number

            }
            val avg = listOf(sum).average()

            println("This i the avg $avg")
        }
        calculateAverage()


        /* Opgave 4
        Write a method that returns if a user has input a valid CPR number.
        A valid CPR number has:
        10 Digits.
        The first 2 digits are not above 31.
        The middle 2 digits are not above 12.
        The method returns true if the CPR number is valid, false if it is not.
        */

        println("Skriv CPR-nummer her:")
        val personCPRnumber = readln()   // CPR skal være String

        val result = cprFunction(personCPRnumber)

        if (result) {
            println("The $personCPRnumber is valid")
        } else {
            println("The $personCPRnumber is invalid")
        }


        // Opgave 5
        println("Opgave 5")
        println("Enter YES if you want to see the output :")
        val input: String = readln()
        if (input.uppercase() == "YES") {
            val oneToHundred = 1..100
            counter(oneToHundred)
        }


        // opgave 6
        println("opgave 6")
        println("skriv dit fulde navn her:")
        var USEFullname = readln()
        abbreviations(USEFullname)


        // opgave 7
        println("vil du se opgave 7 skriv YES")
        val next: String = readln()
        if (next.uppercase() == "YES") {
            val grades: List<Int> = listOf(30, 45, 34, 76, 60)
            calculateGrade(grades)

        }






        // opagve 8

        println("vil du se opgave 8 skriv YES")
        val opg8: String = readln()
        if (opg8.uppercase() == "YES") {
        val ArrayString: List<String> = listOf("hej","hov","halløj","fghjkjhgfdfghjk")

        val Filter  = filterWordsByLength(ArrayString, 6)

        println(Filter)}



    }// Her slutter fun main--------------------------------------------------------------------------------

    // opagve 4
    fun cprFunction(cpr: String): Boolean {

        
        if (cpr.length != 10) return false


        if (!cpr.all { it.isDigit() }) return false

        val day = cpr.substring(0, 2).toInt()
        if (day > 31 || day < 1) return false

        val month = cpr.substring(2, 4).toInt()
        if (month > 12 || month < 1) return false

        return true
    }


    /* Opgave 5
    Write a program that prints the numbers from 1 to 100.
    But for multiples of three print “Fizz” instead of the number and for the multiples of five print “Buzz”.
    For numbers which are multiples of both three and five print “FizzBuzz”.
    */


    fun counter(range: IntRange) {
        for (i in range) {
            if (i % 3 == 0 && i % 5 == 0) {
                println("FizzBuzz")
            } else if (i % 3 == 0) {
                println("Fizz")
            } else if (i % 5 == 0) {
                println("Buzz")
            } else {
                println(i)
            }
        }
    }


    /* Opgave6
    Write a program that takes your full name as input and displays the abbreviations
    of the first and middle names except the last name which is displayed as it is.
    */



    fun abbreviations(name: String) {

        val words = name.split(" ")

        var result = ""

        for (i in words.indices) {

            if (i == words.size - 1) {
                // he rberuger vi -1 for at vælge det sidste index
                result += words[i]
            } else {

                result += words[i][0] + " "
            }
        }

        println(result)
    }


    /*Opgave 7


    */



    fun calculateGrade(grades1: List<Int>) {
        for (g in grades1) {
            if (g in 60..70) {
                println("$g is a C")
            } else if (g in 10..59) {
                println("$g is below C")
            } else {
                println("$g is outside range")
            }
        }
    }


    /* Opgave 8
    Write a Kotlin function named filterWordsByLength that takes in a list of strings
    and a minimum length,and returns a list containing only the words that have a length
    greater than or equal to the specified minimum length.
    Use filter function and lambda expressions
    */



    fun filterWordsByLength (words: List<String>,minLength: Int): List<String> {

        return words.filter { it.length >= minLength}

    }

