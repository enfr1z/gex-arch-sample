package ru.tech.core.service;

import ru.tech.core.domain.Bank;

public interface BankServicePort {
    Bank createBank(String bik, String name);
}
