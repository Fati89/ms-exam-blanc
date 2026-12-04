package benakka.inventoryservice.query.controllers;

import benakka.inventoryservice.query.entities.Product;
import benakka.inventoryservice.query.queries.GetAllProductsQuery;
import benakka.inventoryservice.query.queries.GetProductQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/products")
public class ProductQueryController {
    private QueryGateway queryGateway;

    public ProductQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/all")
    public CompletableFuture<List<Product>> getAllProduct(){
        CompletableFuture<List<Product>> response = queryGateway.query(
                new GetAllProductsQuery(),
                ResponseTypes.multipleInstancesOf(Product.class));
        return response;
    }

    @GetMapping("/product/{productId}")
    public CompletableFuture<Product> getProductStatement(@PathVariable String productId) {
        return queryGateway.query(
                new GetProductQuery(productId),
                ResponseTypes.instanceOf(Product.class));
    }
}

