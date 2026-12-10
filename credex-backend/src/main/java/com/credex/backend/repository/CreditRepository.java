
package com.credex.backend.repository;

import com.credex.backend.entity.CreditAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CreditRepository
        extends JpaRepository<CreditAccount, Long> {
}
