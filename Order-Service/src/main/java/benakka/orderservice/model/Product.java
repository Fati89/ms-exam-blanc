package benakka.orderservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class Product {
    private String id;
    private String name;
    private double price;
    private int quantity;
    private ProductStatus status;
    private Category category;
}