package com.portfolio.ledgershield.repository;
import com.portfolio.ledgershield.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface TransactionRepository extends JpaRepository<Transaction,Long> {
 Optional<Transaction> findByReference(String reference);
 List<Transaction> findTop100ByOrderByCreatedAtDesc();
 long countByRiskLevel(String riskLevel);
 long countByStatus(String status);
}
