package kh.edu.istad.stockms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.apachecommons.CommonsLog;

import java.time.Instant;
import java.util.List;
import java.util.UUID;


@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "warehouses")
public class Warehouse {
    @Id
    @GeneratedValue (strategy = GenerationType.UUID)
    private UUID id;

    @Column(length = 100, nullable = false,unique = true)
    private String name;

    @Column(length = 200, nullable = false)
    private String locationAddress;

    @Column(length = 200)
    private String locationMap;

    @Column(nullable = false)
    private Instant createdAt;
    private Instant updatedAt;
}

