package io.securero.ccverifier

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CreditCardValidatorTest {

    @Test
    fun testValidVisaCard() {
        assertTrue(CreditCardValidator.isValidCreditCard("4532015112830366"))
    }

    @Test
    fun testValidMastercard() {
        assertTrue(CreditCardValidator.isValidCreditCard("5555555555554444"))
    }

    @Test
    fun testValidAmex() {
        assertTrue(CreditCardValidator.isValidCreditCard("378282246310005"))
    }

    @Test
    fun testInvalidChecksum() {
        assertFalse(CreditCardValidator.isValidCreditCard("4532015112830367"))
    }

    @Test
    fun testTooShort() {
        assertFalse(CreditCardValidator.isValidCreditCard("123456789"))
    }

    @Test
    fun testTooLong() {
        assertFalse(CreditCardValidator.isValidCreditCard("12345678901234567890"))
    }

    @Test
    fun testNonDigits() {
        assertFalse(CreditCardValidator.isValidCreditCard("4532a15112830366"))
    }

    @Test
    fun testWithSpaces() {
        assertTrue(CreditCardValidator.isValidCreditCard("4532 0151 1283 0366"))
    }

    @Test
    fun testWithDashes() {
        assertTrue(CreditCardValidator.isValidCreditCard("4532-0151-1283-0366"))
    }
}