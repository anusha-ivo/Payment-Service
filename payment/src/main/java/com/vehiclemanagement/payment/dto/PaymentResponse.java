package com.vehiclemanagement.payment.dto;

import lombok.Data;

@Data
public class PaymentResponse {

    private Long id;
    private Long bookingId;
    private Double amount;
    private String status;
}
