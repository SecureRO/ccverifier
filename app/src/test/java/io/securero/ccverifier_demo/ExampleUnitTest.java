package io.securero.ccverifier_demo;

import org.junit.Test;

import static org.junit.Assert.*;

import io.securero.ccverifier.CreditCardValidator;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
public class ExampleUnitTest {
    @Test
    public void addition_isCorrect() {
        CreditCardValidator.INSTANCE.isValidCreditCard("12345678");
    }
}