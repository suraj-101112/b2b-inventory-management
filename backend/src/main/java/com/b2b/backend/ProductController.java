package com.b2b.backend;

import java.util.List;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "${FRONTEND_URL:http://localhost:5173}")
public class ProductController {

    private final JdbcTemplate jdbc;

    public ProductController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping
    public List<Map<String, Object>> getAll() {
        return jdbc.queryForList("SELECT * FROM products");
    }

    @PostMapping
    public void add(@RequestBody Map<String, Object> p) {
        try {
            jdbc.update(
                "INSERT INTO products (product_name, category, description, price, supplier_id) VALUES (?,?,?,?,?)",
                p.get("product_name"), p.get("category"), p.get("description"),
                p.get("price"), p.get("supplier_id"));
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Supplier ID exist nahi karta");
        }
    }

    @PutMapping("/{id}")
    public void update(@PathVariable int id, @RequestBody Map<String, Object> p) {
        try {
            int updated = jdbc.update(
                "UPDATE products SET product_name = ?, category = ?, description = ?, price = ?, supplier_id = ? WHERE product_id = ?",
                p.get("product_name"), p.get("category"), p.get("description"),
                p.get("price"), p.get("supplier_id"), id);
            if (updated == 0) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product nahi mila");
            }
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Supplier ID exist nahi karta");
        }
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        try {
            jdbc.update("DELETE FROM products WHERE product_id = ?", id);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                "Is product ki inventory entry hai, pehle use hatao");
        }
    }
}