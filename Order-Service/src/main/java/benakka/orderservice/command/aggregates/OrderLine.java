package benakka.orderservice.command.aggregates;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Builder
public class OrderLine {
    String orderId;
    private String id;
    private String productId;
    private int quantity;
    private double unitPrice;
    private double discount;
}
