package benakka.inventoryservice.query.entities;

import benakka.inventoryservice.query.enums.ProductStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Builder

public class Product {
    @Id
    private String id;
    private String name;
    private double price;
    private int quantity;
    private ProductStatus status;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}
