package com.portfolio.ledgershield.service;
import com.portfolio.ledgershield.dto.CreateTransactionRequest;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;
class RiskEngineTest {
 private final RiskEngine engine=new RiskEngine();
 @Test void lowRiskTransaction(){var r=engine.assess(new CreateTransactionRequest("R1","A1",new BigDecimal("100"),"INR","UPI",1,0));assertEquals("LOW",r.level());}
 @Test void highRiskTransaction(){var r=engine.assess(new CreateTransactionRequest("R2","A1",new BigDecimal("200000"),"INR","CARD",30,10));assertEquals("HIGH",r.level());assertTrue(r.score()<=100);}
}
