package benakka.orderservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public class OrderLineAddedEvent {
    String orderId;
    String id;
    String productId;
    int quantity;
    double unitPrice;
    double discount;
}
