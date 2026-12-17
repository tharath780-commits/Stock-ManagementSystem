package kh.edu.istad.stockms.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "purchase_orders")
public class PurchaseOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(length = 30, nullable = false, unique = true)
    private String orderNumber;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private PurchaseOrderStatus status = PurchaseOrderStatus.DRAFT;

    @ManyToOne
    private Supplier supplier;

    @ManyToOne
    private Warehouse warehouse;

    @ManyToOne
    private User createdBy;

    private Instant orderDate;
    private Instant expectedDate;
    private Instant receivedAt;

    @Column(precision = 12, scale = 2)
    private BigDecimal totalAmount;

    @Column(length = 255)
    private String note;

    private Instant createdAt;
    private Instant updatedAt;

    @OneToMany(mappedBy = "purchaseOrder")
    private List<PurchaseOrderItem> items;
}
