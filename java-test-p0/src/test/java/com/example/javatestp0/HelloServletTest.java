package com.example.javatestp0;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Simple unit tests for the application
 */
public class HelloServletTest {

    @Test
    public void testSimpleAssertion() {
        // A simple test to verify JUnit is working
        assertTrue(true, "Basic assertion should pass");
    }

    @Test
    public void testStringEquality() {
        String expected = "java-test-p0";
        String actual = "java-test-p0";
        assertEquals(expected, actual, "Strings should match");
    }
}
