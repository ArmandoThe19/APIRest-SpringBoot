package com.cavosh.cafe.cafe.service;

import com.cavosh.cafe.cafe.model.Cafe;
import com.cavosh.cafe.cafe.repository.CafeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CafeService {

    private final CafeRepository repo;

    public CafeService(CafeRepository repo) {
        this.repo = repo;
    }

    public List<Cafe> findAll() {
        return repo.findAll();
    }

    public Cafe findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Cafe create(Cafe cafe) {
        return repo.save(cafe);
    }

    public Cafe update(Long id, Double price) {
        Cafe existing = repo.findById(id).orElse(null);
        if (existing == null) return null;
        existing.setPrice(price);
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
