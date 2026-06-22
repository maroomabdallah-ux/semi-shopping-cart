package com.services.order_service.service;

import com.services.order_service.dto.PaymentRequest;
import com.services.order_service.entity.Order;
import com.services.order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
@Service
public class OrderService {
    private final OrderRepository repository;
    private final RestTemplate restTemplate;

    public OrderService(OrderRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    public Order createOrder(Order order) {

        Boolean available = restTemplate.getForObject(
                "http://localhost:8083/api/inventory/check?product={p}&quantity={q}",
                Boolean.class,
                order.getProductName(),
                order.getQuantity()
        );

        if (available == null || !available) {
            throw new RuntimeException("Product not available in stock");
        }

        // Save first so we have ID
        Order saved = repository.save(order);

        String paymentResponse = restTemplate.postForObject(
                "http://localhost:8082/api/payments",
                new PaymentRequest(saved.getId(), saved.getPrice()),
                String.class
        );

        // optional: saved.setStatus("PAID"); repository.save(saved);
        return saved;
    }

    public List<Order> getAllOrders() {
        return repository.findAll();
    }
}
