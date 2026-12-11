package tej.practice.SmartBank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tej.practice.SmartBank.entity.Account;

import java.util.List;

@Repository
public interface AccountRepository extends JpaRepository <Account,Long>{
    List<Account> findByCustomerId(Long Customer_Id);
}
