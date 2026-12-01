package com.portfolio.ledgershield.service;
import com.portfolio.ledgershield.dto.*;
import com.portfolio.ledgershield.model.Transaction;
import com.portfolio.ledgershield.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
public class TransactionService {
 private final TransactionRepository repository; private final RiskEngine riskEngine;
 public TransactionService(TransactionRepository repository,RiskEngine riskEngine){this.repository=repository;this.riskEngine=riskEngine;}
 @Transactional
 public TransactionResponse create(CreateTransactionRequest request){
  if(repository.findByReference(request.reference()).isPresent())throw new IllegalArgumentException("Transaction reference already exists");
  var assessment=riskEngine.assess(request);
  String status=assessment.level().equals("HIGH")?"REVIEW":"APPROVED";
  var entity=new Transaction(request.reference(),request.accountId(),request.amount(),request.currency(),request.channel(),assessment.score(),assessment.level(),status,assessment.reason());
  return TransactionResponse.from(repository.save(entity));
 }
 public List<TransactionResponse> list(){return repository.findTop100ByOrderByCreatedAtDesc().stream().map(TransactionResponse::from).toList();}
 public TransactionResponse review(Long id,String decision){
  Transaction t=repository.findById(id).orElseThrow(()->new IllegalArgumentException("Transaction not found"));
  if(!List.of("APPROVED","REJECTED","REVIEW").contains(decision))throw new IllegalArgumentException("Decision must be APPROVED, REJECTED or REVIEW");
  t.setStatus(decision);return TransactionResponse.from(repository.save(t));
 }
 public long count(){return repository.count();}
 public long highRisk(){return repository.countByRiskLevel("HIGH");}
 public long pendingReview(){return repository.countByStatus("REVIEW");}
}
