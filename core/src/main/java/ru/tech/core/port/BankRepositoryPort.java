package ru.tech.core.port;

import ru.tech.core.domain.Bank;

import java.util.Optional;

public interface BankRepositoryPort {
    Bank save(Bank bank);
    Optional<Bank> findByBik(String bik);
}