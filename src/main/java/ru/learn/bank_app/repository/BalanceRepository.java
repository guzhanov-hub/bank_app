package ru.learn.bank_app.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.learn.bank_app.entity.Balance;

import java.util.List;
import java.util.Optional;

@Repository
public interface BalanceRepository extends CrudRepository<Balance, Long> {
    Optional<Balance> findByUserId(Long userId);
}
