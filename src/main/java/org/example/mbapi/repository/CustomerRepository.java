package org.example.mbapi.repository;

import org.example.mbapi.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends
        JpaRepository<Customer, Integer> {

    List<Customer> findAllByIsDeletedFalse();

    @Modifying
    @Query(value = """
            UPDATE Customer c
            SET c.isDeleted = TRUE
            WHERE c.phoneNumber = ?1
            """)
    void disableByPhoneNumber(String phoneNumber);

    Optional<Customer> findByPhoneNumberAndIsDeletedFalse(String phoneNumber);

    Optional<Customer> findByPhoneNumber(String phoneNumber);

    boolean existsByEmail(String email);

    boolean existsByPhoneNumber(String phoneNumber);
}