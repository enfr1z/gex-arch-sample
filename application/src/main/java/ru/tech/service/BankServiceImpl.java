package ru.tech.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.tech.core.domain.Bank;
import ru.tech.core.port.BankRepositoryPort;
import ru.tech.core.service.BankServicePort;

@Service
@RequiredArgsConstructor
public class BankServiceImpl implements BankServicePort {

    private final BankRepositoryPort repository;

    public Bank createBank(String bik, String name) {
        Bank bank = new Bank(bik, name);
        return repository.save(bank);
    }
}
