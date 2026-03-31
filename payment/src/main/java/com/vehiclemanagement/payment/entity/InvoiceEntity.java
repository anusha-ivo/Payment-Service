package com.vehiclemanagement.payment.entity;

import lombok.Data;

@Data
public class InvoiceEntity {

    private Long id;
    private Long bookingId;
    private Long paymentId;
    private String invoicePdfUrl;
}
