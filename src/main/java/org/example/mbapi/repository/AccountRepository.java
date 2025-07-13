package org.example.mbapi.repository;

import org.example.mbapi.domain.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByActNo(String actNo);
    List<Account> findByCustomerId(Long customerId);
    void deleteByActNo(String actNo);
    boolean existsByActNo(String actNo);
}