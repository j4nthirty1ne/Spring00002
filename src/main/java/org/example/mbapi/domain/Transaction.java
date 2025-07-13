//package org.example.mbapi.domain;
//
//import jakarta.persistence.*;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//import java.math.BigDecimal;
//import java.time.LocalDate;
//import java.time.LocalTime;
//
//@Getter
//@Setter
//@NoArgsConstructor
//@Entity
//public class Transaction {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private String uuid;
//
//    @ManyToOne
//    @JoinColumn(name = "account_id", nullable = false)
//    private Account account;
//
//    @ManyToOne
//    @JoinColumn(name = "customer_id", nullable = false)
//    private Customer customer;
//
//    @Column(nullable = false)
//    private BigDecimal amount;
//
//    @Enumerated(EnumType.STRING)
//    @Column(nullable = false)
//    private TransactionType transactionType;
//
//    @Column(length = 255)
//    private String remarks;
//
//    @Column(nullable = false)
//    private LocalDate transactionDate;
//
//    @Column(nullable = false)
//    private LocalTime transactionTime;
//}