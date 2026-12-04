package benakka.inventoryservice.command.aggregates;

import benakka.inventoryservice.command.commands.AddCategoryCommand;
import benakka.inventoryservice.events.CategoryCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class CategoryAggregate {
    @AggregateIdentifier
    private String id;
    private String name;
    private String description;

    public CategoryAggregate() {}

    @CommandHandler
    public CategoryAggregate(AddCategoryCommand command) {
        log.info("############## AddCategoryCommand Received ##############");

        AggregateLifecycle.apply(new CategoryCreatedEvent(
                command.getId(),
                command.getName(),
                command.getDescription()
        ));
    }

    @EventSourcingHandler
    public void on(CategoryCreatedEvent event) {
        log.info("############## CategoryCreatedEvent Occured ##############");

        this.id = event.getId();
        this.name = event.getName();
        this.description = event.getDescription();
    }
}
