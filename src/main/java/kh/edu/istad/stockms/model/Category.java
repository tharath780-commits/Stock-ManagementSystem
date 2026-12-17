package kh.edu.istad.stockms.model;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "categories")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 30)
    private String name;

    @Column(length = 255)
    private String icon;

    @ManyToOne
    @JoinColumn(name = "parents_id")
    private Category parentCategory;

    @OneToMany(mappedBy = "category")
    private List<Product> products;
}
