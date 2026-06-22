package com.services.payment_service.service;

import com.services.payment_service.entity.Payment;
import com.services.payment_service.repository.PaymentRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    public Payment save(Payment payment) {
        payment.setStatus("PAID");
        return repository.save(payment);
    }
}
