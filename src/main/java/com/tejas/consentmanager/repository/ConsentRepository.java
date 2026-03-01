package com.tejas.consentmanager.repository;

import com.tejas.consentmanager.entity.ConsentType;
import org.springframework.data.jpa.repository.JpaRepository;
import com.tejas.consentmanager.entity.Consent;
import com.tejas.consentmanager.entity.ConsentStatus;

import java.util.List;

public interface ConsentRepository extends JpaRepository<Consent, Long> {

    List<Consent> findByEmail(String email);

    List<Consent> findByStatus(ConsentStatus status);

    boolean existsByEmailAndConsentType(String email, ConsentType consentType);
}