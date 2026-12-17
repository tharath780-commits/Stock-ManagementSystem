package kh.edu.istad.stockms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.List;
import java.util.UUID;


@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "suppliers")
public class Supplier {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(length = 50 , nullable = false, unique = true)
    private String name;

    @Column(length = 12, nullable = false, unique = true)
    private String phoneNumber;

    @Column(length = 30, nullable = false, unique = true)
    private String email;

    @Column(length = 200)
    private String address;

    @Column(nullable = false)
    private Instant createdAt;
    private Instant updatedAt;

    @OneToMany(mappedBy = "supplier")
    private List<Product> products;

}
