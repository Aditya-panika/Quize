package com.example.quize

// यह एक डेटा क्लास है। यह हमारे सवाल का ढाँचा (structure) बताती है।
// हर सवाल में एक ID, एक सवाल (टेक्स्ट), एक इमेज, चार ऑप्शन और एक सही जवाब होगा।

data class Question(
    val id: Int,
    val question: String,
    val image: Int,
    val optionOne: String,
    val optionTwo: String,
    val optionThree: String,
    val optionFour: String,
    val correctAnswer: Int
)
