package benakka.inventoryservice.query.handlers;

import benakka.inventoryservice.query.entities.Category;
import benakka.inventoryservice.query.queries.GetAllCategoriesQuery;
import benakka.inventoryservice.query.repository.CategoryRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CategoryQueryHandler {
    private CategoryRepository categoryRepository;

    public CategoryQueryHandler(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @QueryHandler
    public List<Category> on(GetAllCategoriesQuery query){
        return categoryRepository.findAll();
    }



}
