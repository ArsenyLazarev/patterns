package org.example.calculator.pattern.strategy;

public interface Operation {
    double calculate(double a, double b);
    String getSymbol();
}