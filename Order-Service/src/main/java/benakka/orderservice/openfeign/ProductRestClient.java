package benakka.orderservice.openfeign;

import benakka.orderservice.model.Product;
import benakka.orderservice.model.ProductStatus;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name ="inventory-service")
public interface ProductRestClient {
    @CircuitBreaker(name = "produit", fallbackMethod = "getDefaultProduit")
    @GetMapping("/inventory/query/produits/{id}")
    Product getProduitById(@PathVariable String id );

    default Product getDefaultProduit( String id,Exception e ) {
        return new Product(id, "NoName",0 ,0, ProductStatus.ABNDON,null);
    }

}
