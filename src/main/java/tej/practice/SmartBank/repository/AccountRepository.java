package tej.practice.SmartBank.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import tej.practice.SmartBank.entity.Account;

@Repository
public interface AccountRepository
        extends JpaRepository<Account, Long> {

    @Query(value = "SELECT * FROM account_tbl WHERE customer_id = :customerId",
            nativeQuery = true)
    List<Account> findByCustomerId(
            @Param("customerId") Long customerId);
}