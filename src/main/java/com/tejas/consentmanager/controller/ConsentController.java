package com.tejas.consentmanager.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.tejas.consentmanager.service.ConsentService;
import com.tejas.consentmanager.entity.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/consents")
@RequiredArgsConstructor
public class ConsentController {

    private final ConsentService consentService;

    // Create Consent
    @PostMapping
    public ResponseEntity<Consent> createConsent(@Valid @RequestBody Consent consent) {
        return ResponseEntity.ok(consentService.createConsent(consent));
    }

    // Get All Consents
    @GetMapping
    public ResponseEntity<List<Consent>> getAllConsents() {
        return ResponseEntity.ok(consentService.getAllConsents());
    }

    // Withdraw Consent
    @PutMapping("/{id}/withdraw")
    public ResponseEntity<Consent> withdrawConsent(@PathVariable Long id) {
        return ResponseEntity.ok(consentService.withdrawConsent(id));
    }

    // Filter by Status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Consent>> getByStatus(@PathVariable ConsentStatus status) {
        return ResponseEntity.ok(consentService.getByStatus(status));
    }
}
