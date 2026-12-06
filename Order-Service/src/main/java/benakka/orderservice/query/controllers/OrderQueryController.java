package benakka.orderservice.query.controllers;

import benakka.orderservice.query.entities.Order;
import benakka.orderservice.query.queries.GetAllOrdersQuery;
import benakka.orderservice.query.queries.GetOrderQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/orders")
@CrossOrigin(origins = "http://localhost:4200")
public class OrderQueryController {

    private QueryGateway queryGateway;

    public OrderQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/all")
    public CompletableFuture<List<Order>> getAllOrders() {

        CompletableFuture<List<Order>> response = queryGateway.query(
                new GetAllOrdersQuery(),
                ResponseTypes.multipleInstancesOf(Order.class)
        );

        return response;
    }

    @GetMapping("/order/{orderId}")
    public CompletableFuture<Order> getOrder(@PathVariable String orderId) {

        return queryGateway.query(
                new GetOrderQuery(orderId),
                ResponseTypes.instanceOf(Order.class)
        );
    }
}

