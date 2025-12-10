package com.civicpulse.controller;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@PreAuthorize("hasRole('ADMIN')")
public class ReportsController {
    private final JdbcTemplate jdbc;
    public ReportsController(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    @GetMapping("/category")
    public ResponseEntity<?> byCategory() {
        String sql = "SELECT category, COUNT(*) as cnt FROM complaints GROUP BY category";
        List<Map<String,Object>> rows = jdbc.queryForList(sql);
        return ResponseEntity.ok(rows);
    }

    @GetMapping("/sla")
    public ResponseEntity<?> sla() {
        String sql = "SELECT " +
                " SUM(CASE WHEN status='Resolved' AND resolution_deadline IS NOT NULL AND created_at <= resolution_deadline THEN 1 ELSE 0 END) as on_time," +
                " SUM(CASE WHEN status='Resolved' THEN 1 ELSE 0 END) as total_resolved" +
                " FROM complaints";
        Map<String,Object> row = jdbc.queryForMap(sql);
        return ResponseEntity.ok(row);
    }

    @GetMapping("/zone")
    public ResponseEntity<?> byZone() {
        String sql = "SELECT zone, COUNT(*) as cnt FROM complaints GROUP BY zone";
        return ResponseEntity.ok(jdbc.queryForList(sql));
    }
}
