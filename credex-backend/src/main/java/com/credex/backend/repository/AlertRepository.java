
package com.credex.backend.repository;

import com.credex.backend.entity.CreditAlert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlertRepository
        extends JpaRepository<CreditAlert, Long> {
}
