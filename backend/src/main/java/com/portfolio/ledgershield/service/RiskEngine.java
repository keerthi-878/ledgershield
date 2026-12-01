package com.portfolio.ledgershield.service;
import com.portfolio.ledgershield.dto.CreateTransactionRequest;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
@Service
public class RiskEngine {
 public record Assessment(double score,String level,String reason) {}
 public Assessment assess(CreateTransactionRequest r){
  double amountSignal=Math.min(r.amount().doubleValue()/200000.0,1.0)*40;
  double velocitySignal=Math.min(r.velocity()/30.0,1.0)*35;
  double locationSignal=Math.min(r.locationDeviation()/10.0,1.0)*25;
  double score=Math.round(Math.min(amountSignal+velocitySignal+locationSignal,100.0)*100.0)/100.0;
  String level=score>=70?"HIGH":score>=35?"MEDIUM":"LOW";
  List<String> reasons=new ArrayList<>();
  if(amountSignal>=15)reasons.add("high transaction amount");
  if(velocitySignal>=15)reasons.add("unusual transaction velocity");
  if(locationSignal>=12)reasons.add("location deviation");
  return new Assessment(score,level,reasons.isEmpty()?"No strong demo risk indicators":String.join(", ",reasons));
 }
}
