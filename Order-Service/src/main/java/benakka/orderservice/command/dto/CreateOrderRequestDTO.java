package benakka.orderservice.command.dto;


import java.time.LocalDate;
import java.util.List;

public record CreateOrderRequestDTO(
        String customerId,
        LocalDate orderDate,
        LocalDate deliveryDate,
        String deliveryAddress
//        List<OrderLineDTO> orderLineDTOS
) {}