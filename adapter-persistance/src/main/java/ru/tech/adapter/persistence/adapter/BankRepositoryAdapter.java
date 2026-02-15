package ru.tech.adapter.persistence.adapter;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.tech.adapter.persistence.entity.BankEntity;
import ru.tech.adapter.persistence.repository.BankRepository;
import ru.tech.core.domain.Bank;
import ru.tech.core.port.BankRepositoryPort;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class BankRepositoryAdapter implements BankRepositoryPort {

    private final BankRepository repository;

    @Override
    @Transactional
    public Bank save(Bank bank) {
        BankEntity entity = new BankEntity(bank.getBik(), bank.getName());
        entity = repository.save(entity);
        return new Bank(entity.getBik(), entity.getName());
    }

    @Override
    public Optional<Bank> findByBik(String bik) {
        return repository.findById(bik)
                .map(e -> new Bank(e.getBik(), e.getName()));
    }
}
