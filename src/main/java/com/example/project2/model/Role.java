package com.example.project2.model;

public enum Role {
    USER("Пользователь"),
    MODERATOR("Модератор"),
    ADMIN("Администратор");

    private final String displayName;

    Role(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
