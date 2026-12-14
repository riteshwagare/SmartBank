package tej.practice.SmartBank;

import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import tej.practice.SmartBank.entity.Customer;
import tej.practice.SmartBank.entity.Account;

import tej.practice.SmartBank.entity.Transaction;
import tej.practice.SmartBank.service.CustomerService;
import tej.practice.SmartBank.service.AccountService;
import tej.practice.SmartBank.service.TransactionService;

@Component
public class BankRunner implements CommandLineRunner {

    private final CustomerService customerService;
    private final AccountService accountService;
    private final TransactionService transactionService;

    public BankRunner(CustomerService customerService,
                      AccountService accountService,
                      TransactionService transactionService) {

        this.customerService = customerService;
        this.accountService = accountService;
        this.transactionService = transactionService;
    }

    @Override
    public void run(String... args) {

        System.out.println("===== SEARCH BY STATUS =====");

        transactionService.getTransactionsByStatus("SUCCESS")
                .forEach(System.out::println);


        System.out.println("===== AMOUNT >= 3000 =====");

        transactionService.getTransactionsByAmount(
                        new BigDecimal("3000"))
                .forEach(System.out::println);


        System.out.println("===== AMOUNT BETWEEN =====");

        transactionService.getTransactionsByRange(
                        new BigDecimal("2000"),
                        new BigDecimal("4000"))
                .forEach(System.out::println);


        System.out.println("===== SEARCH BY TYPE =====");

        transactionService.getTransactionsByType("TRANSFER")
                .forEach(System.out::println);


        System.out.println("===== ACCOUNT HISTORY =====");

        transactionService.getAccountTransactions(1L)
                .forEach(System.out::println);


        System.out.println("===== TOTAL AMOUNTS =====");

        System.out.println("Total Deposit: " +
                transactionService.getTotalAmount("DEPOSIT"));

        System.out.println("Total Withdrawal: " +
                transactionService.getTotalAmount("WITHDRAWAL"));

        System.out.println("Total Transfer: " +
                transactionService.getTotalAmount("TRANSFER"));


        System.out.println("===== QUERY BY EXAMPLE =====");

        Transaction transaction = new Transaction();

        transaction.setTransaction_type("TRANSFER");
        transaction.setStatus("SUCCESS");

        transactionService.searchTransactions(transaction)
                .forEach(System.out::println);
    }
}