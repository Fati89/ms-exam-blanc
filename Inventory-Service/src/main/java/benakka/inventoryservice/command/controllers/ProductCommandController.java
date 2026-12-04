package benakka.inventoryservice.command.controllers;

import benakka.inventoryservice.command.commands.AddCategoryCommand;
import benakka.inventoryservice.command.commands.AddProductCommand;
import benakka.inventoryservice.command.dto.AddNewCategoryRequestDTO;
import benakka.inventoryservice.command.dto.AddNewProductRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/products")
public class ProductCommandController {

    private CommandGateway commandGateway;
    private EventStore eventStore;

    public ProductCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/add")
    public CompletableFuture<String> addNewProduct(@RequestBody AddNewProductRequestDTO request) {

        CompletableFuture<String> response = commandGateway.send(new AddProductCommand(
                UUID.randomUUID().toString(),
                request.name(),
                request.price(),
                request.quantity(),
                request.status(),
                request.categoryId()
        ));

        return response;
    }

    @GetMapping("/events/{productId}")
    public Stream eventStore(@PathVariable String productId) {
        return eventStore.readEvents(productId).asStream();
    }
}