package benakka.orderservice.command.aggregates;

import benakka.orderservice.command.commands.AddOrderLineCommand;
import benakka.orderservice.command.commands.CreateOrderCommand;
import benakka.orderservice.command.enums.OrderStatus;
import benakka.orderservice.events.OrderCreatedEvent;
import benakka.orderservice.events.OrderLineAddedEvent;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Aggregate
@Slf4j
public class OrderAggregate {
    @AggregateIdentifier
    private String id;
    private String customerId;
    private LocalDate orderDate;
    private LocalDate deliveryDate;
    private String deliveryAddress;
    private OrderStatus status;

    private List<OrderLine> orderLines = new ArrayList<>();

    public OrderAggregate() {}

    @CommandHandler
    public OrderAggregate(CreateOrderCommand command) {

        log.info("############## CreateOrderCommand Received ##############");

        AggregateLifecycle.apply(new OrderCreatedEvent(
                command.getId(),
                command.getCustomerId(),
                command.getOrderDate(),
                command.getDeliveryDate(),
                command.getDeliveryAddress(),
                OrderStatus.CREATED
        ));
    }

    @CommandHandler
    public void handle(AddOrderLineCommand command) {

        log.info("############## AddOrderLineCommand Received ##############");
        AggregateLifecycle.apply(new OrderLineAddedEvent(
                command.getOrderId(),
                command.getId(),
                command.getProductId(),
                command.getQuantity(),
                command.getUnitPrice(),
                command.getDiscount()
        ));
    }

    @EventSourcingHandler
    public void on(OrderCreatedEvent event) {

        log.info("############## OrderCreatedEvent Occured ##############");

        this.id = event.getId();
        this.customerId = event.getCustomerId();
        this.orderDate = event.getOrderDate();
        this.deliveryDate = event.getDeliveryDate();
        this.deliveryAddress = event.getDeliveryAddress();
        this.status = event.getStatus();
    }

    @EventSourcingHandler
    public void on(OrderLineAddedEvent event) {

        log.info("############## OrderLineAddedEvent Occured ##############");

        this.orderLines.add(new OrderLine(
                event.getOrderId(),
                event.getId(),
                event.getProductId(),
                event.getQuantity(),
                event.getUnitPrice(),
                event.getDiscount()
        ));
    }
}