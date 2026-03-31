package com.vehiclemanagement.payment.controller;



import com.vehiclemanagement.payment.dto.PaymentRequest;
import com.vehiclemanagement.payment.dto.PaymentResponse;
import com.vehiclemanagement.payment.service.PaymentService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;


    @PostMapping
    public ResponseEntity<PaymentResponse> createPayment(
            @Valid @RequestBody PaymentRequest request) {

        PaymentResponse response = paymentService.createPayment(request);

        return ResponseEntity.ok(response);
    }


    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponse> getPayment(
            @PathVariable Long id) {

        PaymentResponse response = paymentService.getPayment(id);

        return ResponseEntity.ok(response);
    }


    @PostMapping("/refund/{id}")
    public ResponseEntity<String> refundPayment(
            @PathVariable Long id) {

        String response = paymentService.refundPayment(id);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/methods")
    public ResponseEntity<List<String>> getPaymentMethods() {

        List<String> methods = paymentService.getPaymentMethods();

        return ResponseEntity.ok(methods);
    }

    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Payment Service is running");
    }
}
