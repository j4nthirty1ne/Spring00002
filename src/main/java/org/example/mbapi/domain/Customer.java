package org.example.mbapi.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column (nullable = false, length = 150)
    private String fullName;

    @Column (nullable = false, length = 10)
    private String gender;

    @Column (nullable = true, length = 100, unique = true)
    private String email;

    @Column (nullable = false, length = 15, unique = true)
    private String phoneNumber;

    @Column (columnDefinition = "TEXT")
    private String remarks;

    @Column (nullable = false)
    private boolean isDeleted;

//    Relationships (HAS-A)
    @OneToMany(mappedBy = "customer")
    private List<Account> accounts;

//    @OneToOne(mappedBy = "customer")
//    private KYC kyc;
}
