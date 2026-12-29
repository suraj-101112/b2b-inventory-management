package com.b2b.backend;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "${FRONTEND_URL:http://localhost:5173}")
public class PaymentController {

    private final JdbcTemplate jdbc;

    public PaymentController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping
    public List<Map<String, Object>> getAll() {
        return jdbc.queryForList(
            "SELECT p.payment_id, p.order_id, r.shop_name, p.payment_date, p.amount, "
            + "p.payment_method, p.payment_status "
            + "FROM payments p "
            + "LEFT JOIN orders o ON o.order_id = p.order_id "
            + "LEFT JOIN retailers r ON r.retailer_id = o.retailer_id "
            + "ORDER BY p.payment_id");
    }

    @PostMapping
    public void add(@RequestBody Map<String, Object> body) {
        Object oid = body.get("order_id");
        Object amt = body.get("amount");
        Object method = body.get("payment_method");
        if (oid == null || amt == null || method == null
                || oid.toString().isBlank() || amt.toString().isBlank() || method.toString().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Order, amount aur method zaroori hain");
        }
        int orderId;
        BigDecimal amount;
        try {
            orderId = Integer.parseInt(oid.toString().trim());
            amount = new BigDecimal(amt.toString().trim());
        } catch (NumberFormatException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Number galat hai");
        }
        if (amount.signum() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Amount 0 se zyada hona chahiye");
        }
        try {
            jdbc.update(
                "INSERT INTO payments (order_id, amount, payment_method, payment_status) VALUES (?, ?, ?, 'Pending')",
                orderId, amount, method.toString().trim());
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ye order ID exist nahi karta");
        }
    }

    @PutMapping("/{id}/status")
    public void updateStatus(@PathVariable int id, @RequestBody Map<String, Object> body) {
        Object st = body.get("payment_status");
        if (st == null || st.toString().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Status zaroori hai");
        }
        int updated = jdbc.update(
            "UPDATE payments SET payment_status = ? WHERE payment_id = ?", st.toString().trim(), id);
        if (updated == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment nahi mili");
        }
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        jdbc.update("DELETE FROM payments WHERE payment_id = ?", id);
    }
}