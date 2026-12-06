package benakka.orderservice.command.aggregates;


import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
@Data
public class OrderLine {

    private String id;
    private String productId;
    private int quantity;
    private double unitPrice;
    private double discount;

    public OrderLine() {}

    public OrderLine(String id, String productId, int quantity, double unitPrice, double discount) {
        this.id = id;
        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.discount = discount;
    }
}