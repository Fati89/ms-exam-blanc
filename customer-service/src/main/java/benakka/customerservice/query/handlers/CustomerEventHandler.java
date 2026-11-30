package benakka.customerservice.query.handlers;

import benakka.customerservice.events.*;
import benakka.customerservice.query.entities.Customer;
import benakka.customerservice.query.repository.CustomerRepository;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CustomerEventHandler {
    private CustomerRepository customerRepository;

    public CustomerEventHandler(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @EventHandler
    public void on(CustomerCreatedEvent event){
        log.info("================ Query Side CustomerCreatedEvent Received ================");
        Customer customer = Customer.builder()
                .id(event.getId())
                .name(event.getName())
                .email(event.getEmail())
                .tel(event.getTel())
                .build();
        customerRepository.save(customer);
    }
}
