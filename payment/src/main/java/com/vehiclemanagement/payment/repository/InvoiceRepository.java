package com.vehiclemanagement.payment.repository;



import com.vehiclemanagement.payment.config.SqlProvider;
import com.vehiclemanagement.payment.entity.InvoiceEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class InvoiceRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private SqlProvider sqlProvider;


    public Long create(InvoiceEntity invoice) {
        String sql = sqlProvider.getQuery("invoice.create");

        return jdbcTemplate.queryForObject(
                sql,
                Long.class,
                invoice.getBookingId(),
                invoice.getPaymentId(),
                invoice.getInvoicePdfUrl()
        );
    }


    public InvoiceEntity findByPaymentId(Long paymentId) {
        String sql = sqlProvider.getQuery("invoice.findByPaymentId");

        try {
            return jdbcTemplate.queryForObject(
                    sql,
                    (rs, rowNum) -> {
                        InvoiceEntity invoice = new InvoiceEntity();
                        invoice.setId(rs.getLong("id"));
                        invoice.setBookingId(rs.getLong("booking_id"));
                        invoice.setPaymentId(rs.getLong("payment_id"));
                        invoice.setInvoicePdfUrl(rs.getString("invoice_pdf_url"));
                        return invoice;
                    },
                    paymentId
            );
        } catch (EmptyResultDataAccessException ex) {
            return null;
        }
    }
}