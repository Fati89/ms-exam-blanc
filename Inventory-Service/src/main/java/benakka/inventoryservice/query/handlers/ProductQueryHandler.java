package benakka.inventoryservice.query.handlers;

import benakka.inventoryservice.query.entities.Product;
import benakka.inventoryservice.query.queries.GetAllCategoriesQuery;
import benakka.inventoryservice.query.queries.GetAllProductsQuery;
import benakka.inventoryservice.query.queries.GetProductQuery;
import benakka.inventoryservice.query.repository.ProductRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ProductQueryHandler {
    private ProductRepository productRepository;

    public ProductQueryHandler(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @QueryHandler
    public List<Product> on(GetAllProductsQuery query){
        return productRepository.findAll();
    }

    @QueryHandler
    public Product on(GetProductQuery query){
        return productRepository.findById(query.getId()).get();
    }



}
