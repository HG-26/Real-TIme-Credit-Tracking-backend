
package com.credex.backend.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "credit_alerts")
public class CreditAlert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String provider;

    private String message;

    private String severity;

    private String alertDate;

    public CreditAlert() {
    }

    public CreditAlert(
            String provider,
            String message,
            String severity,
            String alertDate) {

        this.provider = provider;
        this.message = message;
        this.severity = severity;
        this.alertDate = alertDate;
    }

    public Long getId() {
        return id;
    }

    public String getProvider() {
        return provider;
    }

    public String getMessage() {
        return message;
    }

    public String getSeverity() {
        return severity;
    }

    
@JsonProperty("date")
public String getAlertDate() {
    return alertDate;
}
    public void setId(Long id) {
        this.id = id;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public void setAlertDate(String alertDate) {
        this.alertDate = alertDate;
    }
}
