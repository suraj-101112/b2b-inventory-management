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
@RequestMapping("/api/orders")
@CrossOrigin(origins = "${FRONTEND_URL:http://localhost:5173}")
public class OrderController {

    private final JdbcTemplate jdbc;

    public OrderController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping
    public List<Map<String, Object>> getAll() {
        return jdbc.queryForList(
            "SELECT o.order_id, o.retailer_id, r.retailer_name, r.shop_name, "
            + "o.order_date, o.total_amount, o.order_status "
            + "FROM orders o LEFT JOIN retailers r ON r.retailer_id = o.retailer_id "
            + "ORDER BY o.order_id");
    }

    @PostMapping
    public void add(@RequestBody Map<String, Object> body) {
        Object rid = body.get("retailer_id");
        Object amt = body.get("total_amount");
        if (rid == null || amt == null || rid.toString().isBlank() || amt.toString().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Retailer aur amount zaroori hain");
        }
        int retailerId;
        BigDecimal amount;
        try {
            retailerId = Integer.parseInt(rid.toString().trim());
            amount = new BigDecimal(amt.toString().trim());
        } catch (NumberFormatException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Number galat hai");
        }
        if (amount.signum() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Amount 0 se zyada hona chahiye");
        }
        try {
            jdbc.update(
                "INSERT INTO orders (retailer_id, total_amount, order_status) VALUES (?, ?, 'Pending')",
                retailerId, amount);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ye retailer ID exist nahi karta");
        }
    }

    @PutMapping("/{id}/status")
    public void updateStatus(@PathVariable int id, @RequestBody Map<String, Object> body) {
        Object st = body.get("order_status");
        if (st == null || st.toString().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Status zaroori hai");
        }
        int updated = jdbc.update(
            "UPDATE orders SET order_status = ? WHERE order_id = ?", st.toString().trim(), id);
        if (updated == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Order nahi mila");
        }
    }

    @DeleteMapping("/{id}")
    @org.springframework.transaction.annotation.Transactional
    public void delete(@PathVariable int id) {
        try {
            jdbc.update("DELETE FROM order_details WHERE order_id = ?", id);
            jdbc.update("DELETE FROM orders WHERE order_id = ?", id);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                "Is order ke payments hain, pehle unhe hatao");
        }
    }
}