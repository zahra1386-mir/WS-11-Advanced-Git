package com.ap;

public class BasicCalculator implements Calculator {
    @Override
    public int add(int a, int b) {
        return a + b;
    }

    @Override
    public int subtract(int a, int b) {
        return a - b;
    }

    @Override
    public int multiply(int a, int b) {
        int result = 0;
        int count = Math.abs(b);

        for (int i = 0; i < count; i++) {
            result += a;
        }
        if (b<0){
            result = -result;
        }
        return result;
    }
}