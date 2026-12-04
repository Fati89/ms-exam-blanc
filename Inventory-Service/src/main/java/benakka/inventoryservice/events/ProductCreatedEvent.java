package benakka.inventoryservice.events;

import benakka.inventoryservice.query.enums.ProductStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public class ProductCreatedEvent {
    private String id;
    private String name;
    private double price;
    private int quantity;
    private ProductStatus status;
    private String categoryId;
}
