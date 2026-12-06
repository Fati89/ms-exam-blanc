package benakka.orderservice.query.handlers;

import benakka.orderservice.events.OrderCreatedEvent;
import benakka.orderservice.events.OrderLineAddedEvent;
import benakka.orderservice.query.entities.Order;
import benakka.orderservice.query.entities.OrderLine;
import benakka.orderservice.query.repository.OrderRepository;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class OrderEventHandler {

    private OrderRepository orderRepository;

    public OrderEventHandler(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @EventHandler
    public void on(OrderCreatedEvent event) {

        log.info("============= Query Side OrderCreatedEvent Received =============");

        Order order = Order.builder()
                .id(event.getId())
                .customerId(event.getCustomerId())
                .orderDate(event.getOrderDate())
                .deliveryDate(event.getDeliveryDate())
                .deliveryAddress(event.getDeliveryAddress())
                .status(event.getStatus())
                .build();

        orderRepository.save(order);
    }

    @EventHandler
    public void on(OrderLineAddedEvent event) {

        log.info("============= Query Side OrderLineAddedEvent Received =============");
        Order order = orderRepository.findById(event.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        OrderLine orderLine = OrderLine.builder()
                .id(event.getId())
                .productId(event.getProductId())
                .quantity(event.getQuantity())
                .unitPrice(event.getUnitPrice())
                .discount(event.getDiscount())
                .order(order)
                .build();

        order.getOrderLines().add(orderLine);

        orderRepository.save(order);
    }
}