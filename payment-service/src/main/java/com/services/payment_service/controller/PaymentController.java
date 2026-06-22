package com.services.payment_service.controller;

import com.services.payment_service.dto.PaymentRequest;
import com.services.payment_service.entity.Payment;
import com.services.payment_service.repository.PaymentRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @PostMapping
    public String pay(@RequestBody PaymentRequest request) {
        return "PAID"; // later: real logic + DB
    }
}