package ru.learn.bank_app.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.learn.bank_app.entity.Operation;

import java.util.Date;
import java.util.List;

@Repository
public interface OperationRepository extends CrudRepository<Operation, Long> {
    @Query(value = """
            select *
            from operations
            where user_id = :userId
            and date(oper_date) between :startDate and :endDate""", nativeQuery = true)
    List<Operation> findByUserIdAndOperDateBetween(Long userId, Date startDate, Date endDate);

}
