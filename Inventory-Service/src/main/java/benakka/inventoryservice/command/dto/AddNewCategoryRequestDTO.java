package benakka.inventoryservice.command.dto;

public record AddNewCategoryRequestDTO(
        String name,
        String description
) {}