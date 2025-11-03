package org.example.calculator.pattern.factory;

import org.example.calculator.pattern.strategy.*;
import java.util.ResourceBundle;

public class OperationFactory {
    private ResourceBundle messages;

    public OperationFactory(ResourceBundle messages) {
        this.messages = messages;
    }

    public Operation createOperation(int choice) {
        switch (choice) {
            case 1: return new Addition();
            case 2: return new Subtraction();
            case 3: return new Multiplication();
            case 4: return new Division();
            default: throw new IllegalArgumentException(messages.getString("invalid_choice"));
        }
    }

    public void displayOperations() {
        System.out.println("1. " + messages.getString("addition"));
        System.out.println("2. " + messages.getString("subtraction"));
        System.out.println("3. " + messages.getString("multiplication"));
        System.out.println("4. " + messages.getString("division"));
    }
}