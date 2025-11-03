package org.example.calculator.pattern.singleton;

import java.util.Locale;
import java.util.ResourceBundle;

public class LocaleManager {
    private static LocaleManager instance;
    private Locale currentLocale;
    private ResourceBundle messages;

    private LocaleManager() {
        setLocale("en");
    }

    public static LocaleManager getInstance() {
        if (instance == null) {
            instance = new LocaleManager();
        }
        return instance;
    }

    public void setLocale(String language) {
        this.currentLocale = new Locale(language);
        this.messages = ResourceBundle.getBundle("i18n/messages", currentLocale);
    }

    public ResourceBundle getMessages() {
        return messages;
    }

    public Locale getCurrentLocale() {
        return currentLocale;
    }
}