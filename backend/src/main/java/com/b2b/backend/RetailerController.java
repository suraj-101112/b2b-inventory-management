package com.b2b.backend;

import java.util.List;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/retailers")
@CrossOrigin(origins = "${FRONTEND_URL:http://localhost:5173}")
public class RetailerController {

    private final JdbcTemplate jdbc;

    public RetailerController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping
    public List<Map<String, Object>> getAll() {
        return jdbc.queryForList("SELECT * FROM retailers");
    }

    @PostMapping
    public void add(@RequestBody Map<String, Object> r) {
        jdbc.update(
            "INSERT INTO retailers (retailer_name, shop_name, phone, email, address) VALUES (?,?,?,?,?)",
            r.get("retailer_name"), r.get("shop_name"), r.get("phone"),
            r.get("email"), r.get("address"));
    }

    @PutMapping("/{id}")
    public void update(@PathVariable int id, @RequestBody Map<String, Object> r) {
        jdbc.update(
            "UPDATE retailers SET retailer_name = ?, shop_name = ?, phone = ?, email = ?, address = ? WHERE retailer_id = ?",
            r.get("retailer_name"), r.get("shop_name"), r.get("phone"),
            r.get("email"), r.get("address"), id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        try {
            jdbc.update("DELETE FROM retailers WHERE retailer_id = ?", id);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                "Is retailer ke orders hain, pehle unhe hatao");
        }
    }
}