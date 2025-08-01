package org.example.mbapi.repository;

import org.example.mbapi.domain.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository
        extends JpaRepository<Account, Integer> {

    boolean existsByActNo(String actNo);
}
