package benakka.orderservice.command.dto;


import java.time.LocalDate;

public record CreateOrderRequestDTO(
        String customerId,
        LocalDate orderDate,
        LocalDate deliveryDate,
        String deliveryAddress
) {}