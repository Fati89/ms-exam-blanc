package benakka.orderservice.events;

import benakka.orderservice.command.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;
import java.util.Date;

@Getter @AllArgsConstructor
public class OrderCreatedEvent {
    String id;
    String customerId;
    LocalDate orderDate;
    LocalDate deliveryDate;
    String deliveryAddress;
    OrderStatus status;
    private Double totalAmount;

    public OrderCreatedEvent(
            String id,
            String customerI,
            LocalDate orderDate,
            LocalDate deliveryDate,
            String deliveryAddress,
            OrderStatus status) {

        this.id = id;
        this.customerId = customerI;
        this.orderDate = orderDate;
        this.deliveryDate = deliveryDate;
        this.deliveryAddress = deliveryAddress;
        this.status = status;

        this.totalAmount = 300.0;

//        this.totalAmount = ligneCommandeRequestDTO.stream()
//                .mapToDouble(ligne ->
//                        ligne.prixUnitaire() * ligne.quantite()
//                                * (1 - ligne.remise() / 100.0)
//                )
//                .sum();
    }
}
