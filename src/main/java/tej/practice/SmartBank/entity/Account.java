package tej.practice.SmartBank.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "ACCOUNT_TBL")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Account {

    @Id
    @Column(name = "Account_ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Account_id;
    @Column(name = "Customer_ID",nullable = false)
    private Long Customer_id;
    @Column(name = "Account_Type",nullable = false)
    private String Acc_type;
    @Column(nullable = false,precision = 15,scale = 2,name = "Account_Balance")
    private BigDecimal Balance;
    @Column(nullable = false)
    private String status;
    @Column(updatable = false)
    private LocalDateTime CreatedAt;
    @Column(insertable = false)
    private LocalDateTime updatedAt;
}
