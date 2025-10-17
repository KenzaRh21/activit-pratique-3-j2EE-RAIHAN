package org.example.billingservice.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import org.example.billingservice.model.Customer;

@Entity
@NoArgsConstructor @AllArgsConstructor @Getter @Setter
@Builder
public class Bill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date billingDate;
    private long customerId;
    @OneToMany (mappedBy = "bill")
    private List<ProductItem> productItems= new ArrayList<>();
@Transient private Customer customer;
}
