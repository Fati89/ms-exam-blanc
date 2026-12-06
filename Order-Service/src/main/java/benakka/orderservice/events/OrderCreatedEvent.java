package benakka.orderservice.events;

import benakka.orderservice.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter @AllArgsConstructor
public class OrderCreatedEvent {
    String id;
    String customerId;
    LocalDate orderDate;
    LocalDate deliveryDate;
    String deliveryAddress;
    OrderStatus status;
}
