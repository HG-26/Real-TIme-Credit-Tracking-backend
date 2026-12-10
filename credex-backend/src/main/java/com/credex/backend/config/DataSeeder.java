
package com.credex.backend.config;

import com.credex.backend.entity.CreditAccount;
import com.credex.backend.entity.CreditAlert;

import com.credex.backend.repository.CreditRepository;
import com.credex.backend.repository.AlertRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedDatabase(
            CreditRepository creditRepository,
            AlertRepository alertRepository) {

        return args -> {

            if (creditRepository.count() == 0) {

                creditRepository.save(new CreditAccount(
                    "AWS",
                    "Cloud Computing",
                    18500.0,
                    6500.0,
                    25000.0,
                    LocalDate.of(2027, 2, 15),
                    "Healthy"
                ));

                creditRepository.save(new CreditAccount(
                    "Google Cloud",
                    "Cloud Computing",
                    12000.0,
                    8000.0,
                    20000.0,
                    LocalDate.of(2027, 1, 10),
                    "Healthy"
                ));

                creditRepository.save(new CreditAccount(
                    "OpenAI",
                    "AI Infrastructure",
                    8750.0,
                    11250.0,
                    20000.0,
                    LocalDate.of(2026, 12, 25),
                    "Expiring Soon"
                ));

                creditRepository.save(new CreditAccount(
                    "Azure",
                    "Cloud Computing",
                    6000.0,
                    14000.0,
                    20000.0,
                    LocalDate.of(2027, 3, 20),
                    "Low Balance"
                ));

                creditRepository.save(new CreditAccount(
                    "Supabase",
                    "Database",
                    3000.0,
                    2000.0,
                    5000.0,
                    LocalDate.of(2027, 4, 10),
                    "Healthy"
                ));
            }

            if (alertRepository.count() == 0) {

                alertRepository.save(new CreditAlert(
                    "OpenAI",
                    "Credits are expiring soon.",
                    "warning",
                    "Today"
                ));

                alertRepository.save(new CreditAlert(
                    "Azure",
                    "Available credit balance is running low.",
                    "critical",
                    "Today"
                ));

                alertRepository.save(new CreditAlert(
                    "AWS",
                    "Credit monitoring is active.",
                    "info",
                    "Yesterday"
                ));
            }
        };
    }
}
