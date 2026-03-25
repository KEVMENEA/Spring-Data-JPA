package com.istad.springdataJpa.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(length = 20, unique = true, nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;


    private BigDecimal price;
    private String picture;
    private Boolean isAvailable;


    @ManyToOne
    @JoinColumn(name = "categoryId")
    private Category category;

    @OneToMany(mappedBy = "product")
    private List<OrderLine> orderLines;

}
