package com.example.demo.enums;


public enum Role {
    ROLE_USER,
    ROLE_ADMIN,
    ROLE_MODERATOR;

    public String getValue() {
        return this.name();
    }
}
