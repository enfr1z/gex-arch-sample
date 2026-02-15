package ru.tech.core.domain;


import lombok.Getter;

@Getter
public class Bank {
    private final String bik;
    private final String name;

    public Bank(String bik, String name) {
        this.bik = bik;
        this.name = normalizeName(name);
    }

    private String normalizeName(String name) {
        return name == null ? null : name.trim().toUpperCase();
    }
}
