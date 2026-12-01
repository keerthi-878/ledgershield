package com.portfolio.ledgershield.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
@Entity
@Table(name="transactions", indexes={@Index(name="idx_txn_status",columnList="status"),@Index(name="idx_txn_created",columnList="createdAt")})
public class Transaction {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=80) private String reference;
 @Column(nullable=false,length=80) private String accountId;
 @Column(nullable=false,precision=18,scale=2) private BigDecimal amount;
 @Column(nullable=false,length=3) private String currency;
 @Column(nullable=false,length=30) private String channel;
 @Column(nullable=false) private double riskScore;
 @Column(nullable=false,length=20) private String riskLevel;
 @Column(nullable=false,length=20) private String status;
 @Column(nullable=false,length=500) private String riskReason;
 @Column(nullable=false) private Instant createdAt=Instant.now();
 protected Transaction() {}
 public Transaction(String reference,String accountId,BigDecimal amount,String currency,String channel,double riskScore,String riskLevel,String status,String riskReason){
  this.reference=reference;this.accountId=accountId;this.amount=amount;this.currency=currency;this.channel=channel;this.riskScore=riskScore;this.riskLevel=riskLevel;this.status=status;this.riskReason=riskReason;
 }
 public Long getId(){return id;} public String getReference(){return reference;} public String getAccountId(){return accountId;}
 public BigDecimal getAmount(){return amount;} public String getCurrency(){return currency;} public String getChannel(){return channel;}
 public double getRiskScore(){return riskScore;} public String getRiskLevel(){return riskLevel;} public String getStatus(){return status;}
 public String getRiskReason(){return riskReason;} public Instant getCreatedAt(){return createdAt;}
 public void setStatus(String status){this.status=status;}
}
