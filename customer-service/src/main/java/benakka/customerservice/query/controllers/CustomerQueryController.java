package benakka.customerservice.query.controllers;

import benakka.customerservice.query.entities.Customer;
import benakka.customerservice.query.queries.GetCustomerQuery;
import benakka.customerservice.query.queries.GetAllCustomersQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/customers")
public class CustomerQueryController {
    private QueryGateway queryGateway;

    public CustomerQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/all")
    public CompletableFuture<List<Customer>> getAllCustomer(){
        CompletableFuture<List<Customer>> response = queryGateway.query(
                new GetAllCustomersQuery(),
                ResponseTypes.multipleInstancesOf(Customer.class));
        return response;
    }

    @GetMapping("/customer/{customerId}")
    public CompletableFuture<Customer> getCustomerStatement(@PathVariable String customerId) {
        return queryGateway.query(
                new GetCustomerQuery(customerId),
                ResponseTypes.instanceOf(Customer.class));
    }
}

