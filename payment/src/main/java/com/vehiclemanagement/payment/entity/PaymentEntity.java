package com.vehiclemanagement.payment.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class PaymentEntity {

    private Long id;
    private Long bookingId;
    private Double amount;
    private String status;
    private LocalDateTime date;
}
