package benakka.customerservice.query.handlers;

import benakka.customerservice.query.entities.Customer;
import benakka.customerservice.query.queries.GetCustomerQuery;
import benakka.customerservice.query.queries.GetAllCustomersQuery;
import benakka.customerservice.query.repository.CustomerRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CustomerQueryHandler {
    private CustomerRepository customerRepository;

    public CustomerQueryHandler(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @QueryHandler
    public List<Customer> on(GetAllCustomersQuery query){
        return customerRepository.findAll();
    }

    @QueryHandler
    public Customer on(GetCustomerQuery query){
        return customerRepository.findById(query.getId()).get();
    }


}
