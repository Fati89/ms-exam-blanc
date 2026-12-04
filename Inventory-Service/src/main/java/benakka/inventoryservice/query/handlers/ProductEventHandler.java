package benakka.inventoryservice.query.handlers;

import benakka.inventoryservice.events.ProductCreatedEvent;
import benakka.inventoryservice.query.entities.Product;
import benakka.inventoryservice.query.enums.ProductStatus;
import benakka.inventoryservice.query.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class ProductEventHandler {
    private ProductRepository productRepository;

    public ProductEventHandler(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @EventHandler
    public void on(ProductCreatedEvent event){
        log.info("================ Query Side ProductCreatedEvent Received ================");
        Product product = Product.builder()
                .id(event.getId())
                .name(event.getName())
                .price(event.getPrice())
                .status(event.getStatus())
                .build();
        productRepository.save(product);
    }
}