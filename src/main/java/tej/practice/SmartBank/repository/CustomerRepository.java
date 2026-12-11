package tej.practice.SmartBank.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import tej.practice.SmartBank.entity.Customer;

@Repository
public interface CustomerRepository extends CrudRepository<Customer,Long> {

}
