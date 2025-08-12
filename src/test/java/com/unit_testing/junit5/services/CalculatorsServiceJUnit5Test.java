package com.unit_testing.junit5.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
// OR use static import for cleaner code:
// import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorsServiceJUnit5Test {

    @Test
    public void addTwoNumbersTest() {
        int result = CalculatorService.add2Numbers(12, 45);
        int expected = 57;

        Assertions.assertEquals(expected, result, "The addition of 12 and 45 should be 57");
        // OR with static import: assertEquals(expected, result, "The addition of 12 and 45 should be 57");
    }
}
