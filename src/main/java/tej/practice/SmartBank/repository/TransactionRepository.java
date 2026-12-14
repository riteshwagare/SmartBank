package tej.practice.SmartBank.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import tej.practice.SmartBank.entity.Transaction;

@Repository
public interface TransactionRepository
        extends JpaRepository<Transaction, Long> {

    @Query(value = "SELECT * FROM transaction_tbl ORDER BY transaction_time DESC, transaction_id DESC",
            nativeQuery = true)
    List<Transaction> findLatestTransactions();

    List<Transaction> findByStatus(String status);

    List<Transaction> findByAmountGreaterThanEqual(
            BigDecimal amount);

    List<Transaction> findByAmountBetween(
            BigDecimal min, BigDecimal max);

    List<Transaction> findByStatusAndAmountGreaterThanEqual(
            String status, BigDecimal amount);

    @Query("SELECT t FROM Transaction t WHERE t.transaction_type = :type")
    List<Transaction> findByTransactionType(
            @Param("type") String type);

    @Query(value = """
        SELECT * FROM transaction_tbl
        WHERE sender_account_id = :accountId
        OR receiver_account_id = :accountId
        ORDER BY transaction_time DESC
        """, nativeQuery = true)
    List<Transaction> findAccountTransactions(
            @Param("accountId") Long accountId);

    @Query(value = """
        SELECT COALESCE(SUM(amount), 0)
        FROM transaction_tbl
        WHERE transaction_type = :type
        AND status = 'SUCCESS'
        """, nativeQuery = true)
    BigDecimal getTotalAmountByType(
            @Param("type") String type);




}