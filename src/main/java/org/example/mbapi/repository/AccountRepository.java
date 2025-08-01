package org.example.mbapi.repository;

import org.example.mbapi.domain.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Integer> {
    Optional<Account> findByActNo(String actNo);

    Optional<List<Account>> findByCustomer_PhoneNumber(String customerPhoneNumber);

    boolean existsByCustomer_PhoneNumberAndAccountTypeType(String phoneNumber, String typeName);
}
