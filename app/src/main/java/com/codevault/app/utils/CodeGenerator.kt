package com.codevault.app.utils

import kotlin.random.Random

object CodeGenerator {
    data class VoucherCode(
        val code: String,
        val pin: String,
        val discount: String
    )

    fun generateCode(platform: String): VoucherCode {
        val prefix = when (platform) {
            "Amazon" -> "AMZ"
            "Flipkart" -> "FK"
            "PlayStore" -> "PS"
            else -> "CODE"
        }

        val randomCode = prefix + generateRandomString(10).uppercase()
        val randomPin = (100000..999999).random().toString()
        val discounts = listOf("10% OFF", "15% OFF", "20% OFF", "25% OFF", "30% OFF", "₹100 OFF", "₹200 OFF")
        val randomDiscount = discounts.random()

        return VoucherCode(
            code = randomCode,
            pin = randomPin,
            discount = randomDiscount
        )
    }

    private fun generateRandomString(length: Int): String {
        val chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"
        return (1..length)
            .map { chars[Random.nextInt(chars.length)] }
            .joinToString("")
    }
}