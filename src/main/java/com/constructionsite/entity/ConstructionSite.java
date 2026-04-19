package com.constructionsite.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "construction_sites")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ConstructionSite {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @ManyToOne
    @JoinColumn(name = "manager_id")
    private User manager;

    @OneToMany(mappedBy = "site", cascade = CascadeType.ALL)
    private List<Task> tasks;

    @OneToMany(mappedBy = "site", cascade = CascadeType.ALL)
    private List<SiteMaterial> siteMaterials;

    public enum Status {
        ACTIVE, PAUSED, COMPLETED
    }
}