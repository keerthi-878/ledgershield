package com.portfolio.ledgershield.controller;
import com.portfolio.ledgershield.dto.CreateTransactionRequest;
import com.portfolio.ledgershield.repository.TransactionRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest(webEnvironment=SpringBootTest.WebEnvironment.RANDOM_PORT)
class TransactionControllerTest {
 @LocalServerPort int port;
 @Autowired TestRestTemplate rest;
 @Autowired TransactionRepository repository;
 @Test void createsTransaction(){String ref="TEST-"+System.nanoTime();var req=new CreateTransactionRequest(ref,"ACC-1",new BigDecimal("250"),"INR","UPI",1,0);var response=rest.postForEntity("http://localhost:"+port+"/api/transactions",req,Object.class);assertEquals(HttpStatus.CREATED,response.getStatusCode());}
}
