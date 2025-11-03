package org.example.calculator;

import org.example.calculator.pattern.factory.OperationFactory;
import org.example.calculator.pattern.singleton.LocaleManager;
import org.example.calculator.pattern.strategy.Operation;
import java.util.*;

public class CalculatorApp {
    private LocaleManager localeManager;
    private OperationFactory operationFactory;
    private Scanner scanner;

    public CalculatorApp() {
        this.localeManager = LocaleManager.getInstance();
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        chooseLanguage();

        this.operationFactory = new OperationFactory(localeManager.getMessages());
        ResourceBundle messages = localeManager.getMessages();

        System.out.println(messages.getString("welcome"));

        while (true) {
            try {
                System.out.println("\n" + messages.getString("choose_operation"));
                operationFactory.displayOperations();
                System.out.println("5. " + "Change language / Сменить язык");
                System.out.println("6. " + "Exit / Выход");

                int choice = getIntInput();

                if (choice == 5) {
                    chooseLanguage();
                    messages = localeManager.getMessages();
                    operationFactory = new OperationFactory(messages);
                    continue;
                }

                if (choice == 6) {
                    break;
                }

                Operation operation = operationFactory.createOperation(choice);

                System.out.print(messages.getString("enter_first"));
                double a = getDoubleInput();

                System.out.print(messages.getString("enter_second"));
                double b = getDoubleInput();

                double result = operation.calculate(a, b);
                System.out.println(messages.getString("result") + a + " " +
                        operation.getSymbol() + " " + b + " = " + result);

            } catch (ArithmeticException e) {
                System.out.println(messages.getString("error_division"));
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        scanner.close();
    }

    private void chooseLanguage() {
        System.out.println("Choose language / Выберите язык:");
        System.out.println("1. English");
        System.out.println("2. Русский");

        int langChoice = getIntInput();
        if (langChoice == 1) {
            localeManager.setLocale("en");
        } else if (langChoice == 2) {
            localeManager.setLocale("ru");
        }
    }

    private int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(localeManager.getMessages().getString("invalid_number"));
            }
        }
    }

    private double getDoubleInput() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(localeManager.getMessages().getString("invalid_number"));
            }
        }
    }
}