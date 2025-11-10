package com.cavosh.cafe.cafe.controller;

import com.cavosh.cafe.cafe.model.Cafe;
import com.cavosh.cafe.cafe.service.CafeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cavosh/cafes")
public class CafeController {

    private final CafeService service;

    public CafeController(CafeService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Cafe>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cafe> getById(@PathVariable Long id) {
        Cafe cafe = service.findById(id);
        return cafe != null ? ResponseEntity.ok(cafe) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Cafe> create(@RequestBody Cafe payload) {
        if (payload.getPrice() == null) return ResponseEntity.badRequest().build();
        return ResponseEntity.ok(service.create(new Cafe(payload.getPrice())));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cafe> update(@PathVariable Long id, @RequestBody Cafe payload) {
        if (payload.getPrice() == null) return ResponseEntity.badRequest().build();
        Cafe updated = service.update(id, payload.getPrice());
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
