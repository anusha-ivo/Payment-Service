package com.vehiclemanagement.payment.service;



import com.vehiclemanagement.payment.dto.PaymentRequest;
import com.vehiclemanagement.payment.dto.PaymentResponse;
import com.vehiclemanagement.payment.entity.InvoiceEntity;
import com.vehiclemanagement.payment.entity.PaymentEntity;
import com.vehiclemanagement.payment.exceptions.PaymentException;
import com.vehiclemanagement.payment.repository.InvoiceRepository;
import com.vehiclemanagement.payment.repository.PaymentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private InvoiceRepository invoiceRepository;

    public PaymentResponse createPayment(PaymentRequest request) {

        validatePaymentRequest(request);

        PaymentEntity entity = mapToEntity(request);
        entity.setStatus("SUCCESS");
        entity.setDate(LocalDateTime.now());

        Long paymentId = paymentRepository.create(entity);
        entity.setId(paymentId);

        InvoiceEntity invoice = buildInvoice(entity);
        invoiceRepository.create(invoice);

        return mapToResponse(entity);
    }

    public PaymentResponse getPayment(Long id) {

        PaymentEntity payment = getPaymentOrThrow(id);

        return mapToResponse(payment);
    }


    public String refundPayment(Long id) {

        PaymentEntity payment = getPaymentOrThrow(id);

        if ("REFUNDED".equals(payment.getStatus())) {
            throw new PaymentException(
                    "Payment already refunded",
                    HttpStatus.BAD_REQUEST,
                    "PAYMENT_ALREADY_REFUNDED"
            );
        }

        paymentRepository.updateStatus(id, "REFUNDED");

        return "Refund successful";
    }


    public List<String> getPaymentMethods() {
        return List.of("UPI", "CREDIT_CARD", "NET_BANKING");
    }



    private void validatePaymentRequest(PaymentRequest request) {
        if (request == null) {
            throw new PaymentException(
                    "Payment request cannot be null",
                    HttpStatus.BAD_REQUEST,
                    "INVALID_PAYMENT_REQUEST"
            );
        }
    }

    private PaymentEntity getPaymentOrThrow(Long id) {
        PaymentEntity payment = paymentRepository.findById(id);

        if (payment == null) {
            throw new PaymentException(
                    "Payment not found with id: " + id,
                    HttpStatus.NOT_FOUND,
                    "PAYMENT_NOT_FOUND"
            );
        }
        return payment;
    }

    private PaymentEntity mapToEntity(PaymentRequest request) {
        PaymentEntity entity = new PaymentEntity();
        entity.setBookingId(request.getBookingId());
        entity.setAmount(request.getAmount());
        return entity;
    }

    private PaymentResponse mapToResponse(PaymentEntity entity) {
        PaymentResponse response = new PaymentResponse();
        response.setId(entity.getId());
        response.setBookingId(entity.getBookingId());
        response.setAmount(entity.getAmount());
        response.setStatus(entity.getStatus());
        return response;
    }

    private InvoiceEntity buildInvoice(PaymentEntity payment) {
        InvoiceEntity invoice = new InvoiceEntity();
        invoice.setBookingId(payment.getBookingId());
        invoice.setPaymentId(payment.getId());
        invoice.setInvoicePdfUrl("http://invoice.com/" + payment.getId() + ".pdf");
        return invoice;
    }
}
