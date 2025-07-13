//package org.example.mbapi.domain;
//
//import jakarta.persistence.*;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//@Getter
//@Setter
//@NoArgsConstructor
//@Entity
//public class KYC {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private String uuid;
//
//    @Column(length = 12, nullable = false, unique = true)
//    private String nationalCardId;
//
//    @Column(nullable = false, unique = true)
//    private boolean isVerified;
//
//    @Column(nullable = false, unique = true)
//    private boolean isDeleted;
//
//    @OneToOne
//    private Customer customer;
//
//}
