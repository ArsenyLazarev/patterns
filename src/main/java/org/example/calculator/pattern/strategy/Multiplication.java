package org.example.calculator.pattern.strategy;

public class Multiplication implements Operation {
    @Override
    public double calculate(double a, double b) {
        return a * b;
    }

    @Override
    public String getSymbol() {
        return "*";
    }
}