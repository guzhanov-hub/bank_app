package ru.learn.bank_app.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.learn.bank_app.entity.User;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {
}
