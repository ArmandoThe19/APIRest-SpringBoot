package com.cavosh.cafe.cafe.repository;

import com.cavosh.cafe.cafe.model.Cafe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CafeRepository extends JpaRepository<Cafe, Long> {
    // Aquí puedes añadir consultas personalizadas si lo necesitas
}
