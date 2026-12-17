package kh.edu.istad.stockms.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(length = 100, nullable = false)
    private String name;



    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private Double priceUnit;
    @Column(nullable = false)
    private BigDecimal priceOut;

    @Column(nullable = false)
    private Boolean isAvailable;

    private Integer alertQuantity;

    private String unitOfMeasure;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @ManyToOne
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;

}