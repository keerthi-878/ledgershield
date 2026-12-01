package com.portfolio.ledgershield.controller;
import com.portfolio.ledgershield.dto.*;
import com.portfolio.ledgershield.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api")
@CrossOrigin(origins={
    "http://localhost:5173",
    "http://localhost:5174",
    "https://ledgershield-nu.vercel.app"
})
public class TransactionController {
 private final TransactionService service;
 public TransactionController(TransactionService service){this.service=service;}
 @PostMapping("/transactions") @ResponseStatus(HttpStatus.CREATED)
 public TransactionResponse create(@Valid @RequestBody CreateTransactionRequest request){return service.create(request);}
 @GetMapping("/transactions") public List<TransactionResponse> list(){return service.list();}
 @PatchMapping("/transactions/{id}/decision") public TransactionResponse decision(@PathVariable Long id,@RequestParam String status){return service.review(id,status.toUpperCase());}
 @GetMapping("/metrics") public Object metrics(){return java.util.Map.of("totalTransactions",service.count(),"highRisk",service.highRisk(),"pendingReview",service.pendingReview());}
 @GetMapping("/health") public Object health(){return java.util.Map.of("status","ok","service","ledgershield");}
}
