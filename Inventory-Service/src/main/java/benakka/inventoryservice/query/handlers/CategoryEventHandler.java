package benakka.inventoryservice.query.handlers;

import benakka.inventoryservice.events.CategoryCreatedEvent;
import benakka.inventoryservice.query.entities.Category;
import benakka.inventoryservice.query.repository.CategoryRepository;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CategoryEventHandler {
    private CategoryRepository categoryRepository;

    public CategoryEventHandler(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @EventHandler
    public void on(CategoryCreatedEvent event){
        log.info("================ Query Side CategoryCreatedEvent Received ================");
        Category category = Category.builder()
                .id(event.getId())
                .name(event.getName())
                .description(event.getDescription())
                .build();
        categoryRepository.save(category);
    }
}
