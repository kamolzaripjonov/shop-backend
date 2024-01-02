package kamol.code.backend.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    private double price;

    @JsonBackReference("category-products")
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @JsonBackReference("user-products")
    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;
}
