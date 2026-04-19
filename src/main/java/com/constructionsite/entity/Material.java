package com.constructionsite.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import java.util.UUID;
import java.math.BigDecimal;

@Entity
@Table(name = "materials")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Material {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String unit;

    @Column(name = "price_per_unit")
    private BigDecimal pricePerUnit;

    @OneToMany(mappedBy = "material", cascade = CascadeType.ALL)
    private List<SiteMaterial> siteMaterials;
}