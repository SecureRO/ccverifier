package io.securero.ccverifier

object CreditCardValidator {

    /**
     * Validates a credit card number using the Luhn algorithm.
     *
     * @param cardNumber The credit card number as a string (may include spaces or dashes).
     * @return true if the card number is valid, false otherwise.
     */
    fun isValidCreditCard(cardNumber: String): Boolean {
        // Remove spaces and dashes
        val cleaned = cardNumber.replace(Regex("[\\s-]"), "")

        // Check if all digits and length between 13 and 19
        if (!cleaned.matches(Regex("\\d{13,19}"))) return false

        // Luhn algorithm
        val digits = cleaned.reversed().map { it.digitToInt() }
        var sum = 0

        for (i in digits.indices) {
            var digit = digits[i]
            if (i % 2 == 1) { // Double every second digit from the right
                digit *= 2
                if (digit > 9) digit -= 9
            }
            sum += digit
        }

        return sum % 10 == 0
    }
}