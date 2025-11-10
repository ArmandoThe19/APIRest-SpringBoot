package com.cavosh.cafe.cafe.model;

import jakarta.persistence.*;

@Entity
@Table(name = "cafes")
public class Cafe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Double price;

    public Cafe() { }

    public Cafe(Double price) {
        this.price = price;
    }

    public Long getId() { return id; }
    public Double getPrice() { return price; }

    public void setId(Long id) { this.id = id; }
    public void setPrice(Double price) { this.price = price; }
}
