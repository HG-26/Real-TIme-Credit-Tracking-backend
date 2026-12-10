
package com.credex.backend.controller;

import com.credex.backend.dto.DashboardOverviewDTO;
import com.credex.backend.entity.CreditAccount;
import com.credex.backend.service.CreditService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/credits")
public class CreditController {

    private final CreditService creditService;

    public CreditController(CreditService creditService) {
        this.creditService = creditService;
    }

    // Dashboard overview
    @GetMapping("/overview")
    public DashboardOverviewDTO getOverview() {

        return creditService.getDashboardOverview();
    }

    // All providers
    @GetMapping("/providers")
    public List<CreditAccount> getProviders() {

        return creditService.getAllProviders();
    }

    // Single provider
    @GetMapping("/providers/{id}")
    public CreditAccount getProvider(@PathVariable Long id) {

        return creditService.getProviderById(id);
    }
}
