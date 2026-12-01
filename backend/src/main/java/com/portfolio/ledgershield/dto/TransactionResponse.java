package com.portfolio.ledgershield.dto;
import com.portfolio.ledgershield.model.Transaction;
import java.math.BigDecimal;
import java.time.Instant;
public record TransactionResponse(Long id,String reference,String accountId,BigDecimal amount,String currency,String channel,double riskScore,String riskLevel,String status,String riskReason,Instant createdAt) {
 public static TransactionResponse from(Transaction t){return new TransactionResponse(t.getId(),t.getReference(),t.getAccountId(),t.getAmount(),t.getCurrency(),t.getChannel(),t.getRiskScore(),t.getRiskLevel(),t.getStatus(),t.getRiskReason(),t.getCreatedAt());}
}
