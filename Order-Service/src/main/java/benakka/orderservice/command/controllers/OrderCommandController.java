package benakka.orderservice.command.controllers;

import benakka.orderservice.command.commands.AddOrderLineCommand;
import benakka.orderservice.command.commands.CreateOrderCommand;
import benakka.orderservice.command.dto.CreateOrderRequestDTO;
import benakka.orderservice.command.dto.OrderLineDTO;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/orders")
@Slf4j
public class OrderCommandController {

    private CommandGateway commandGateway;
    private EventStore eventStore;

    public OrderCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/add")
    public CompletableFuture<String> createOrder(@RequestBody CreateOrderRequestDTO request) {
        CompletableFuture<String> response = commandGateway.send( new CreateOrderCommand(
            UUID.randomUUID().toString(),
            request.customerId(),
            request.orderDate(),
            request.deliveryDate(),
            request.deliveryAddress()
//            request.orderLineDTOS()
        ));
        return response;
    }

    @PostMapping("/{orderId}/lines/add")
    public CompletableFuture<String> addOrderLine(@PathVariable String orderId, @RequestBody OrderLineDTO request) {

        CompletableFuture<String> response = commandGateway.send(new AddOrderLineCommand(
                orderId,
                UUID.randomUUID().toString(),
                request.productId(),
                request.quantity(),
                request.unitPrice(),
                request.discount()
        ));
        return response;
    }

    @GetMapping("/events/{orderId}")
    public Stream eventStore(@PathVariable String orderId) {
        return eventStore.readEvents(orderId).asStream();
    }
}