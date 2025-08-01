package org.example.mbapi.repository;
import org.example.mbapi.domain.KYC;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KYCRepository extends
        JpaRepository<KYC, String> {

    boolean existsByNationalCardId(String nationalCardId);

}
