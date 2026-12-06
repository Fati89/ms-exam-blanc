package benakka.orderservice.query.entities;

import benakka.orderservice.model.Product;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Builder

public class OrderLine {
    @Id
    private String id;
    private String productId;
    private int quantity;
    private double unitPrice;
    private double discount;
    @ManyToOne(fetch = FetchType.LAZY)
    private Order order;

    @Transient
    private Product product;
}
