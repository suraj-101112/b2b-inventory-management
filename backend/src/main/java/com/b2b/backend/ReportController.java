package com.b2b.backend;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "${FRONTEND_URL:http://localhost:5173}")
public class ReportController {

    private final JdbcTemplate jdbc;

    public ReportController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping
    public Map<String, Object> report() {
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("total_products", jdbc.queryForObject("SELECT COUNT(*) FROM products", Long.class));
        r.put("total_suppliers", jdbc.queryForObject("SELECT COUNT(*) FROM suppliers", Long.class));
        r.put("total_retailers", jdbc.queryForObject("SELECT COUNT(*) FROM retailers", Long.class));
        r.put("total_orders", jdbc.queryForObject("SELECT COUNT(*) FROM orders", Long.class));
        r.put("order_value", jdbc.queryForObject(
            "SELECT COALESCE(SUM(total_amount), 0) FROM orders", BigDecimal.class));
        r.put("payment_amount", jdbc.queryForObject(
            "SELECT COALESCE(SUM(amount), 0) FROM payments", BigDecimal.class));
        r.put("stock", jdbc.queryForList(
            "SELECT p.product_name, i.quantity FROM products p "
            + "JOIN inventory i ON p.product_id = i.product_id"));
        r.put("payments", jdbc.queryForList(
            "SELECT payment_id, order_id, amount, payment_method, payment_status FROM payments"));
        return r;
    }
}