package benakka.customerservice.command.aggregates;

import benakka.customerservice.command.commands.AddCustomerCommand;
import benakka.customerservice.events.*;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class CustomerAggregate {
    @AggregateIdentifier
    private String id;
    private String name;
    private String email;
    private String tel;

    public CustomerAggregate(){}

    @CommandHandler
    public CustomerAggregate(AddCustomerCommand command){
        log.info("############## AddCustomerCommand Received ##############");
        AggregateLifecycle.apply(new CustomerCreatedEvent(
                command.getId(),
                command.getName(),
                command.getEmail(),
                command.getTel()
        ));
    }
    @EventSourcingHandler
    public void on(CustomerCreatedEvent event){
        log.info("############## CustomerCreatedEvent Occured ##############");
        this.id = event.getId();
        this.name = event.getName();
        this.email = event.getEmail();
        this.tel = event.getTel();
    }



}
