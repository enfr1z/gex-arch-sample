package ru.tech.adapter.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.tech.adapter.persistence.entity.BankEntity;

public interface BankRepository extends JpaRepository<BankEntity, String> {
}
