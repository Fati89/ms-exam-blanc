package benakka.orderservice.query.handlers;

import benakka.orderservice.model.Client;
import benakka.orderservice.model.Product;
import benakka.orderservice.openfeign.CustomerRestClient;
import benakka.orderservice.openfeign.ProductRestClient;
import benakka.orderservice.query.entities.Order;
import benakka.orderservice.query.entities.OrderLine;
import benakka.orderservice.query.queries.GetAllOrdersQuery;
import benakka.orderservice.query.queries.GetOrderQuery;
import benakka.orderservice.query.repository.OrderRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderQueryHandler {

    private OrderRepository orderRepository;
    private CustomerRestClient customerRestClient;
    private ProductRestClient productRestClient;

    public OrderQueryHandler(OrderRepository orderRepository, CustomerRestClient customerRestClient, ProductRestClient productRestClient) {
        this.orderRepository = orderRepository;
        this.customerRestClient = customerRestClient;
        this.productRestClient = productRestClient;
    }

    @QueryHandler
    public List<Order> on(GetAllOrdersQuery query) {
        
        List<Order> orders = orderRepository.findAll();

        orders.forEach(order -> {

            Client client = customerRestClient.getClientById(order.getCustomerId());
            order.setClient(client);

//            List<OrderLine> orderLines = order.getOrderLines();
//
//            orderLines.forEach(orderLine -> {
//                Product product = productRestClient.getProduitById(orderLine.getProductId());
//                System.out.println(product);
//                orderLine.setProduct(product);
//            });
//            order.setOrderLines(orderLines);
        });

        return orders;
    }

    @QueryHandler
    public Order on(GetOrderQuery query) {
        return orderRepository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }
}