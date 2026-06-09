package com.example.technicalexercise.Controllers;

import com.example.technicalexercise.Services.BankAccountService;
import com.example.technicalexercise.DataTypes.Transaction;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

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
    public ResponseEntity<Map<String, Double>> getBalance() {
        return ResponseEntity.ok(Map.of("balance", service.retrieveBalance()));
    }

}