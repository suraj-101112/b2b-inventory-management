package com.b2b.backend;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "${FRONTEND_URL:http://localhost:5173}")
public class AuthController {

    private final JdbcTemplate jdbc;

    public AuthController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, Object> body) {
        Object u = body.get("username");
        Object p = body.get("password");
        if (u == null || p == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password");
        }
        List<Map<String, Object>> rows = jdbc.queryForList(
            "SELECT full_name FROM admin WHERE username = ? AND password = ?",
            u.toString(), p.toString());
        if (rows.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password");
        }
        Object name = rows.get(0).get("full_name");
        return Map.of("full_name", name == null ? u.toString() : name.toString());
    }
}