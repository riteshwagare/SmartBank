package tej.practice.SmartBank.service;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import tej.practice.SmartBank.entity.Account;
import tej.practice.SmartBank.repository.AccountRepository;
import tej.practice.SmartBank.repository.TransactionRepository;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;
import tej.practice.SmartBank.entity.Transaction;

import java.math.BigDecimal;

@Service
public class TransactionService {
    private AccountRepository accountRepository;
    private TransactionRepository transactionRepository;


    public TransactionService(
            AccountRepository accountRepository,
            TransactionRepository transactionRepository) {

        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    private Account getAccount(Long id) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Account not found"));

        if (!"ACTIVE".equalsIgnoreCase(account.getStatus())) {
            throw new RuntimeException("Account is inactive");
        }

        return account;
    }

    private void validateAmount(BigDecimal amount) {

        if (amount == null || amount.signum() <= 0) {
            throw new RuntimeException("Invalid amount");
        }

        if (amount.stripTrailingZeros().scale() > 2) {
            throw new RuntimeException("Maximum 2 decimal places allowed");
        }
    }

    private void saveTransaction(
            Long senderId,
            Long receiverId,
            String type,
            BigDecimal amount) {

        Transaction transaction = new Transaction();

        transaction.setSender_account_id(senderId);
        transaction.setReceiver_account_id(receiverId);
        transaction.setTransaction_type(type);
        transaction.setAmount(amount);
        transaction.setStatus("SUCCESS");

        transactionRepository.save(transaction);
    }

    @Transactional
    public void deposit(Long accountId, BigDecimal amount) {

        validateAmount(amount);

        Account account = getAccount(accountId);

        account.setBalance(
                account.getBalance().add(amount));

        accountRepository.save(account);

        saveTransaction(
                null, accountId, "DEPOSIT", amount);
    }

    @Transactional
    public void withdraw(Long accountId, BigDecimal amount) {

        validateAmount(amount);

        Account account = getAccount(accountId);

        if (account.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(
                account.getBalance().subtract(amount));

        accountRepository.save(account);

        saveTransaction(
                accountId, null, "WITHDRAWAL", amount);
    }

    @Transactional
    public void transferMoney(
            Long senderId,
            Long receiverId,
            BigDecimal amount) {

        validateAmount(amount);

        if (senderId.equals(receiverId)) {
            throw new RuntimeException(
                    "Cannot transfer to the same account");
        }

        Account sender = getAccount(senderId);
        Account receiver = getAccount(receiverId);

        if (sender.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        sender.setBalance(
                sender.getBalance().subtract(amount));

        receiver.setBalance(
                receiver.getBalance().add(amount));

        accountRepository.save(sender);
        accountRepository.save(receiver);

        saveTransaction(
                senderId, receiverId, "TRANSFER", amount);
    }

    public List<Transaction> getAllTransactions() {

        return transactionRepository.findAll();
    }

    @Transactional
    public void testRollback(Long senderId, Long receiverId,
                             BigDecimal amount) {

        validateAmount(amount);

        Account sender = getAccount(senderId);
        Account receiver = getAccount(receiverId);

        if (senderId.equals(receiverId)) {
            throw new RuntimeException("Same account");
        }

        if (sender.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient Balance");
        }

        sender.setBalance(sender.getBalance().subtract(amount));

        accountRepository.saveAndFlush(sender);

        System.out.println("Amount deducted from sender");

        throw new RuntimeException("Simulated System Failure");
    }

    public Page<Transaction> getTransactionsByPage(
            int pageNo, int pageSize) {

        Pageable pageable = PageRequest.of(pageNo, pageSize);

        return transactionRepository.findAll(pageable);
    }

    public List<Transaction> sortTransactionsByAmount() {

        Sort sort = Sort.by("amount").descending();

        return transactionRepository.findAll(sort);
    }

    public Page<Transaction> getSortedTransactions(
            int pageNo, int pageSize) {

        Sort sort = Sort.by("amount").descending();

        Pageable pageable =
                PageRequest.of(pageNo, pageSize, sort);

        return transactionRepository.findAll(pageable);
    }

    public List<Transaction> getLatestTransactions() {

        Sort sort = Sort.by("transaction_time").descending();

        return transactionRepository.findAll(sort);
    }

    public List<Transaction> getTransactionsByStatus(
            String status) {

        return transactionRepository.findByStatus(status);
    }

    public List<Transaction> getTransactionsByAmount(
            BigDecimal amount) {

        return transactionRepository
                .findByAmountGreaterThanEqual(amount);
    }

    public List<Transaction> getTransactionsByRange(
            BigDecimal min, BigDecimal max) {

        return transactionRepository
                .findByAmountBetween(min, max);
    }

    public List<Transaction> getTransactionsByType(
            String type) {

        return transactionRepository
                .findByTransactionType(type);
    }

    public List<Transaction> getAccountTransactions(
            Long accountId) {

        return transactionRepository
                .findAccountTransactions(accountId);
    }

    public BigDecimal getTotalAmount(String type) {

        return transactionRepository
                .getTotalAmountByType(type);
    }

    public List<Transaction> searchTransactions(
            Transaction transaction) {

        ExampleMatcher matcher = ExampleMatcher.matchingAll()
                .withIgnoreNullValues()
                .withIgnoreCase();

        Example<Transaction> example =
                Example.of(transaction, matcher);

        return transactionRepository.findAll(example);
    }





}
