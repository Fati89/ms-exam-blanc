package benakka.inventoryservice.command.controllers;

import benakka.inventoryservice.command.commands.AddCategoryCommand;
import benakka.inventoryservice.command.dto.AddNewCategoryRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/categories")
public class CategoryCommandController {

    private CommandGateway commandGateway;
    private EventStore eventStore;

    public CategoryCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/add")
    public CompletableFuture<String> addNewCategory(@RequestBody AddNewCategoryRequestDTO request) {

        CompletableFuture<String> response = commandGateway.send(new AddCategoryCommand(
                UUID.randomUUID().toString(),
                request.name(),
                request.description()
        ));

        return response;
    }

    @GetMapping("/events/{categoryId}")
    public Stream eventStore(@PathVariable String categoryId) {
        return eventStore.readEvents(categoryId).asStream();
    }
}