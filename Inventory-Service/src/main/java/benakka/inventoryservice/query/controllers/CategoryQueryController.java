package benakka.inventoryservice.query.controllers;

import benakka.inventoryservice.query.entities.Category;
import benakka.inventoryservice.query.queries.GetAllCategoriesQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/categorys")
public class CategoryQueryController {
    private QueryGateway queryGateway;

    public CategoryQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/all")
    public CompletableFuture<List<Category>> getAllCategory(){
        CompletableFuture<List<Category>> response = queryGateway.query(
                new GetAllCategoriesQuery(),
                ResponseTypes.multipleInstancesOf(Category.class));
        return response;
    }
}