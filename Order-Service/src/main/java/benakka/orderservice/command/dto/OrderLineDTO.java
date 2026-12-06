package benakka.orderservice.command.dto;

public record OrderLineDTO(
        String productId,
        int quantity,
        double unitPrice,
        double discount
) {}