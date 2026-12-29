package com.b2b.backend;

import java.util.List;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/suppliers")
@CrossOrigin(origins = "${FRONTEND_URL:http://localhost:5173}")
public class SupplierController {

    private final JdbcTemplate jdbc;

    public SupplierController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping
    public List<Map<String, Object>> getAll() {
        return jdbc.queryForList("SELECT * FROM suppliers");
    }

    @PostMapping
    public void add(@RequestBody Map<String, Object> s) {
        jdbc.update(
            "INSERT INTO suppliers (supplier_name, company_name, phone, email, address) VALUES (?,?,?,?,?)",
            s.get("supplier_name"), s.get("company_name"), s.get("phone"),
            s.get("email"), s.get("address"));
    }

    @PutMapping("/{id}")
    public void update(@PathVariable int id, @RequestBody Map<String, Object> s) {
        jdbc.update(
            "UPDATE suppliers SET supplier_name = ?, company_name = ?, phone = ?, email = ?, address = ? WHERE supplier_id = ?",
            s.get("supplier_name"), s.get("company_name"), s.get("phone"),
            s.get("email"), s.get("address"), id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        try {
            jdbc.update("DELETE FROM suppliers WHERE supplier_id = ?", id);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                "Is supplier ke products hain, pehle unhe hatao");
        }
    }
}
