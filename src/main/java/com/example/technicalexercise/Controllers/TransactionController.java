package com.example.technicalexercise.Controllers;

import com.example.technicalexercise.Services.BankAccountService;
import com.example.technicalexercise.DataTypes.Transaction;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final BankAccountService service;

    public TransactionController(BankAccountService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Void> submit(@RequestBody Transaction transaction) {

        service.processTransaction(transaction);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/balance")
    public ResponseEntity<Double> getBalance() {
        return ResponseEntity.ok(service.retrieveBalance());
    }
}