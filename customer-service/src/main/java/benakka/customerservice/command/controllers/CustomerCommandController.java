package benakka.customerservice.command.controllers;

import benakka.customerservice.command.commands.AddCustomerCommand;
import benakka.customerservice.command.dto.AddNewCustomerRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;
import org.axonframework.eventsourcing.eventstore.EventStore;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/customers")
public class CustomerCommandController {

    private CommandGateway commandGateway;
    private EventStore eventStore;
    public CustomerCommandController(CommandGateway commandGateway, EventStore eventStore){
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/add")
    public CompletableFuture<String> addNewCustomer(@RequestBody AddNewCustomerRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(new AddCustomerCommand(
                UUID.randomUUID().toString().toString(),
                request.name(),
                request.email(),
                request.tel()
        ));
        return response;
    }

    @GetMapping("/events/{customerId}")
    public Stream eventStore(@PathVariable String customerId){
        return eventStore.readEvents(customerId).asStream();
    }
}
