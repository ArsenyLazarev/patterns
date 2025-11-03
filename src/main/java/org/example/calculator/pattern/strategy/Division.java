package org.example.calculator.pattern.strategy;

public class Division implements Operation {
    @Override
    public double calculate(double a, double b) {
        if (b == 0) throw new ArithmeticException("Division by zero");
        return a / b;
    }

    @Override
    public String getSymbol() {
        return "/";
    }
}