package com.vehiclemanagement.payment.repository;

import com.vehiclemanagement.payment.config.SqlProvider;
import com.vehiclemanagement.payment.entity.PaymentEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class PaymentRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private SqlProvider sqlProvider;


    public Long create(PaymentEntity payment) {
        String sql = sqlProvider.getQuery("payment.create");

        return jdbcTemplate.queryForObject(
                sql,
                Long.class,
                payment.getBookingId(),
                payment.getAmount(),
                payment.getStatus(),
                payment.getDate()
        );
    }


    public PaymentEntity findById(Long id) {
        String sql = sqlProvider.getQuery("payment.findById");

        try {
            return jdbcTemplate.queryForObject(
                    sql,
                    (rs, rowNum) -> {
                        PaymentEntity payment = new PaymentEntity();
                        payment.setId(rs.getLong("id"));
                        payment.setBookingId(rs.getLong("booking_id"));
                        payment.setAmount(rs.getDouble("amount"));
                        payment.setStatus(rs.getString("status"));
                        payment.setDate(rs.getTimestamp("date").toLocalDateTime());
                        return payment;
                    },
                    id
            );
        } catch (EmptyResultDataAccessException ex) {
            return null;
        }
    }


    public int updateStatus(Long id, String status) {
        String sql = sqlProvider.getQuery("payment.updateStatus");

        return jdbcTemplate.update(sql, status, id);
    }
}