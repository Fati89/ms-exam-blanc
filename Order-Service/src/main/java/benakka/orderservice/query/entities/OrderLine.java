package benakka.orderservice.query.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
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
}
