package tej.practice.SmartBank.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "CUSTOMER_TBL")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Customer_Id")
    private Long customer_id;
    @Column(name = "Customer_Name",nullable = false)
    private String name;
    @Column(name = "Customer_Email",nullable = false,unique = true)
    private String Email;
    @Column(name = "Customer_phoneNo",nullable = false,unique = true)
    private String phone;
    @Column(name = "City")
    private String city;
    @Column(name = "CreatedAT",updatable = false)
    private LocalDateTime createdAt;

}
