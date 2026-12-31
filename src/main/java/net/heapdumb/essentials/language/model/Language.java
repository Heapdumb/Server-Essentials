package net.heapdumb.essentials.language.model;

import java.util.Locale;

public enum Language {
    ENGLISH("en"),
    GERMAN("de");

    private final String code;

    Language(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public static Language fromCode(String code) {
        for (Language language : values()) {
            if (language.code.equalsIgnoreCase(code)) return language;
        }
        return null;
    }

    public static Language fromLocale(Locale locale) {
        Language language = fromCode(locale.getLanguage());
        return language == null ? ENGLISH : language;
    }
}
