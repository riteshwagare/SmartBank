package tej.practice.SmartBank.service;

import org.springframework.stereotype.Service;
import tej.practice.SmartBank.entity.Account;
import tej.practice.SmartBank.repository.AccountRepository;
import tej.practice.SmartBank.repository.CustomerRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AccountService {
    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private Long customerId;
    private String accountType;
    private BigDecimal balance;

    public AccountService(
            AccountRepository accountRepository,
            CustomerRepository customerRepository) {

        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
    }
    public Account createAccount(Long customerId,
                                 String accountType,
                                 BigDecimal balance) {
        this.customerId = customerId;
        this.accountType = accountType;
        this.balance = balance;

        if (!customerRepository.existsById(customerId)) {
            throw new RuntimeException("Customer not found");
        }

        if (balance.signum() < 0) {
            throw new RuntimeException("Invalid balance");
        }

        if (!accountType.equalsIgnoreCase("SAVINGS")
                && !accountType.equalsIgnoreCase("CURRENT")) {
            throw new RuntimeException("Invalid account type");
        }

        Account account = new Account();

        account.setCustomer_id(customerId);
        account.setAcc_type(accountType.toUpperCase());
        account.setBalance(balance);
        account.setStatus("ACTIVE");

        return  accountRepository.save(account);
    }

    public List<Account> getAllAccounts() {

        return accountRepository.findAll();
    }

    public Account getAccountById(Long id) {

        return accountRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Account not found"));
    }

    public BigDecimal checkBalance(Long id) {

        return getAccountById(id).getBalance();
    }

    public List<Account> getCustomerAccounts(Long customerId) {

        return accountRepository.findByCustomerId(customerId);
    }

    public Account deactivateAccount(Long id) {

        Account account = getAccountById(id);

        account.setStatus("INACTIVE");

        return accountRepository.save(account);
    }
}
