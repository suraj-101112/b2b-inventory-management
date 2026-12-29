package com.b2b.backend;

import java.util.List;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/inventory")
@CrossOrigin(origins = "${FRONTEND_URL:http://localhost:5173}")
public class InventoryController {

    private final JdbcTemplate jdbc;

    public InventoryController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private int toInt(Object o) {
        if (o == null || o.toString().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Product ID aur quantity zaroori hain");
        }
        try {
            return Integer.parseInt(o.toString().trim());
        } catch (NumberFormatException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Number galat hai");
        }
    }

    @GetMapping
    public List<Map<String, Object>> getAll() {
        return jdbc.queryForList(
            "SELECT i.inventory_id, i.product_id, p.product_name, i.quantity, i.last_updated "
            + "FROM inventory i JOIN products p ON p.product_id = i.product_id "
            + "ORDER BY i.product_id");
    }

    // Stock badhao: row ho to quantity jodo, na ho to nayi row banao
    @PostMapping("/add-stock")
    public void addStock(@RequestBody Map<String, Object> body) {
        int productId = toInt(body.get("product_id"));
        int qty = toInt(body.get("quantity"));
        if (qty <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantity 0 se zyada honi chahiye");
        }
        try {
            int updated = jdbc.update(
                "UPDATE inventory SET quantity = quantity + ?, last_updated = NOW() WHERE product_id = ?",
                qty, productId);
            if (updated == 0) {
                jdbc.update(
                    "INSERT INTO inventory (product_id, quantity, last_updated) VALUES (?, ?, NOW())",
                    productId, qty);
            }
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ye product ID exist nahi karta");
        }
    }

    // Stock seedha naya number kar do (console ka Update Stock)
    @PutMapping("/{productId}")
    public void setStock(@PathVariable int productId, @RequestBody Map<String, Object> body) {
        int qty = toInt(body.get("quantity"));
        if (qty < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantity negative nahi ho sakti");
        }
        int updated = jdbc.update(
            "UPDATE inventory SET quantity = ?, last_updated = NOW() WHERE product_id = ?",
            qty, productId);
        if (updated == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Inventory entry nahi mili");
        }
    }

    @DeleteMapping("/{productId}")
    public void delete(@PathVariable int productId) {
        jdbc.update("DELETE FROM inventory WHERE product_id = ?", productId);
    }
}