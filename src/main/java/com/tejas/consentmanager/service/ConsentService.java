package com.tejas.consentmanager.service;

import com.tejas.consentmanager.exception.DuplicateConsentException;
import com.tejas.consentmanager.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.tejas.consentmanager.repository.ConsentRepository;
import com.tejas.consentmanager.entity.*;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ConsentService {

    private final ConsentRepository consentRepository;

    // Grant Consent
    public Consent createConsent(Consent consent) {

        if (consentRepository.existsByEmailAndConsentType(
                consent.getEmail(), consent.getConsentType())) {

            throw new DuplicateConsentException(
                    "Consent already exists for this email and consent type");
        }
        consent.setStatus(ConsentStatus.GRANTED);
        consent.setGrantedDate(LocalDateTime.now());
        consent.setWithdrawnDate(null);

        return consentRepository.save(consent);
    }

    // Get All Consents
    public List<Consent> getAllConsents() {
        return consentRepository.findAll();
    }

    // Withdraw Consent
    public Consent withdrawConsent(Long id) {

        Consent consent = consentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Consent not found with id: " + id));

        consent.setStatus(ConsentStatus.WITHDRAWN);
        consent.setWithdrawnDate(LocalDateTime.now());

        return consentRepository.save(consent);
    }

    // Filter by Status
    public List<Consent> getByStatus(ConsentStatus status) {
        return consentRepository.findByStatus(status);
    }
}
