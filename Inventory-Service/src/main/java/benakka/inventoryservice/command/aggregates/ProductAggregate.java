package benakka.inventoryservice.command.aggregates;

import benakka.inventoryservice.command.commands.AddProductCommand;
import benakka.inventoryservice.events.ProductCreatedEvent;
import benakka.inventoryservice.query.enums.ProductStatus;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class ProductAggregate {
    @AggregateIdentifier
    private String id;
    private String name;
    private double price;
    private int quantity;
    private ProductStatus status;
    private String categoryId;

    public ProductAggregate() {}

    @CommandHandler
    public ProductAggregate(AddProductCommand command) {
        log.info("############## AddProductCommand Received ##############");

        AggregateLifecycle.apply(new ProductCreatedEvent(
                command.getId(),
                command.getName(),
                command.getPrice(),
                command.getQuantity(),
                command.getStatus(),
                command.getCategoryId()
        ));
    }

    @EventSourcingHandler
    public void on(ProductCreatedEvent event) {
        log.info("############## ProductCreatedEvent Occured ##############");

        this.id = event.getId();
        this.name = event.getName();
        this.price = event.getPrice();
        this.quantity = event.getQuantity();
        this.status = event.getStatus();
        this.categoryId = event.getCategoryId();
    }
}