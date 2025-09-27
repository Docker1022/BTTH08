package ute.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Entity @Table(name = "products")
public class ProductEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    @Column(name = "product_name", nullable = false, columnDefinition = "nvarchar(200)")
    private String name;

    @Column(nullable = false, precision = 18, scale = 2)
    private BigDecimal unitPrice;

    private Integer quantity;

    // Lưu tên file hoặc URL ảnh
    private String image;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private CategoryEntity category;
}
