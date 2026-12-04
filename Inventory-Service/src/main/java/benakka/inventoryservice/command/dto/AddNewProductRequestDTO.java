package benakka.inventoryservice.command.dto;

import benakka.inventoryservice.query.enums.ProductStatus;

public record AddNewProductRequestDTO(
        String name,
        double price,
        int quantity,
        ProductStatus status,
        String categoryId
) {}