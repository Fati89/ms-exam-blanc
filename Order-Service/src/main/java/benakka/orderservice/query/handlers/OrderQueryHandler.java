package benakka.orderservice.query.handlers;

import benakka.orderservice.query.entities.Order;
import benakka.orderservice.query.queries.GetAllOrdersQuery;
import benakka.orderservice.query.queries.GetOrderQuery;
import benakka.orderservice.query.repository.OrderRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderQueryHandler {

    private OrderRepository orderRepository;

    public OrderQueryHandler(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @QueryHandler
    public List<Order> on(GetAllOrdersQuery query) {
        return orderRepository.findAll();
    }

    @QueryHandler
    public Order on(GetOrderQuery query) {
        return orderRepository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }
}