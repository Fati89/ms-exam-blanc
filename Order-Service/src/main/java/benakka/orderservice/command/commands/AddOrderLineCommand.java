package benakka.orderservice.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter @AllArgsConstructor
public class AddOrderLineCommand {
    @TargetAggregateIdentifier
    private String orderId;
    private String id;
    private String productId;
    private int quantity;
    private double unitPrice;
    private double discount;
}
