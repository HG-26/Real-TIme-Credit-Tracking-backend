
package com.credex.backend.controller;

import com.credex.backend.entity.CreditAlert;
import com.credex.backend.service.AlertService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/credits/alerts")
public class AlertController {

    private final AlertService alertService;

    public AlertController(AlertService alertService) {
        this.alertService = alertService;
    }

    @GetMapping
    public List<CreditAlert> getAlerts() {
        return alertService.getAllAlerts();
    }
}
