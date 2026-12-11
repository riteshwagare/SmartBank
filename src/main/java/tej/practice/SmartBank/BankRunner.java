package tej.practice.SmartBank;

import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import tej.practice.SmartBank.entity.Customer;
import tej.practice.SmartBank.entity.Account;
import tej.practice.SmartBank.service.CustomerService;
import tej.practice.SmartBank.service.AccountService;

@Component
public class BankRunner implements CommandLineRunner {

    private final CustomerService customerService;
    private final AccountService accountService;

    public BankRunner(CustomerService customerService,
                      AccountService accountService) {

        this.customerService = customerService;
        this.accountService = accountService;
    }

    @Override
    public void run(String... args) throws Exception {

        Customer customer = new Customer();

        customer.setName("Rahul Patil");
        customer.setEmail("rahul@gmail.com");
        customer.setPhone("9876543210");
        customer.setCity("Kolhapur");

        Customer savedCustomer =
                customerService.registerCustomer(customer);

        System.out.println("Customer Registered Successfully");
        System.out.println(savedCustomer);

        Account account = accountService.createAccount(
                savedCustomer.getCustomer_id(),
                "SAVINGS",
                new BigDecimal("10000.00"));

        System.out.println("Account Created Successfully");
        System.out.println(account);

        System.out.println("All Customers:");

        customerService.getAllCustomers()
                .forEach(System.out::println);

        System.out.println("All Accounts:");

        accountService.getAllAccounts()
                .forEach(System.out::println);

        System.out.println("Account Balance: " +
                accountService.checkBalance(
                        account.getAccount_id()));
    }
}