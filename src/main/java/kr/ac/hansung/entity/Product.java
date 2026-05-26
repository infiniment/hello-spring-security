package kr.ac.hansung.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "상품명을 입력하세요")
    private String name;

    @Column(nullable = false)
    @Min(value = 0, message = "가격은 0원 이상이어야 합니다")
    private int price;

    private String description;

    @Min(value = 0, message = "재고는 0개 이상이어야 합니다")
    private int stock;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public Product(String name, int price, String description, int stock) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.stock = stock;
    }

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }
}
