package com.unit_testing.junit5.services;

public class CalculatorService {

    public static int add2Numbers(int a, int b) {
        return a + b;
    }

    public static int sub2Numbers(int a, int b) {
        return a - b;
    }

    public static int multiple2Numbers(int a, int b) {
        return a * b;
    }

    public static double divide2Number(int a, int b) {
        return (double) a /b;
    }

    public static int sumAnyNumbers(int ...numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }
}
