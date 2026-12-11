package tej.practice.SmartBank.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;
import tej.practice.SmartBank.entity.Customer;
import tej.practice.SmartBank.repository.AccountRepository;
import tej.practice.SmartBank.repository.CustomerRepository;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;

    public CustomerService(CustomerRepository customerRepository, AccountRepository accountRepository) {
        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
    }
    public Iterable<Customer> getAllCustomers() {

        return customerRepository.findAll();
    }

    public Customer getCustomerById(Long id) {

        return customerRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));
    }

    public Customer updateCustomer(Long id, String city) {

        Customer customer = getCustomerById(id);

        customer.setCity(city);

        return customerRepository.save(customer);
    }

    public void deleteCustomer(Long id) {

        getCustomerById(id);

        if (!accountRepository.findByCustomerId(id).isEmpty()) {
            throw new RuntimeException(
                    "Customer has existing bank accounts");
        }
        customerRepository.deleteById(id);
    }

    public long countCustomers() {

        return customerRepository.count();
    }
    public Customer registerCustomer(Customer customer) {
        return customerRepository.save(customer);
    }


    }
