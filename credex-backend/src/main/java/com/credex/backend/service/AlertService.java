
package com.credex.backend.service;

import com.credex.backend.entity.CreditAlert;
import com.credex.backend.repository.AlertRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AlertService {

    private final AlertRepository alertRepository;

    public AlertService(AlertRepository alertRepository) {
        this.alertRepository = alertRepository;
    }

    public List<CreditAlert> getAllAlerts() {
        return alertRepository.findAll();
    }
}
