
package com.credex.backend.service;

import com.credex.backend.dto.DashboardOverviewDTO;
import com.credex.backend.entity.CreditAccount;
import com.credex.backend.repository.CreditRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CreditService {

    private final CreditRepository creditRepository;

    public CreditService(CreditRepository creditRepository) {
        this.creditRepository = creditRepository;
    }

    // Get all connected providers
    public List<CreditAccount> getAllProviders() {
        return creditRepository.findAll();
    }

    // Get provider using ID
    public CreditAccount getProviderById(Long id) {
        return creditRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Provider not found"));
    }

    // Calculate dashboard overview
    public DashboardOverviewDTO getDashboardOverview() {

        List<CreditAccount> providers =
                creditRepository.findAll();

        double totalAvailable = 0;
        double totalUsed = 0;
        double totalAllocated = 0;
        double expiringCredits = 0;

        LocalDate today = LocalDate.now();
        LocalDate expiryLimit = today.plusDays(30);

        for (CreditAccount account : providers) {

            totalAvailable += account.getBalance();
            totalUsed += account.getUsed();
            totalAllocated += account.getAllocated();

            LocalDate expiry = account.getExpiryDate();

            if (expiry != null &&
                !expiry.isBefore(today) &&
                !expiry.isAfter(expiryLimit)) {

                expiringCredits += account.getBalance();
            }
        }

        double utilization = totalAllocated > 0
                ? (totalUsed / totalAllocated) * 100
                : 0;

        return new DashboardOverviewDTO(
                totalAvailable,
                totalUsed,
                totalAllocated,
                utilization,
                expiringCredits
        );
    }
}
