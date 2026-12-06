package benakka.orderservice.openfeign;

import benakka.orderservice.model.Client;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-service")
public interface CustomerRestClient {

    @CircuitBreaker(name = "client", fallbackMethod = "getDefaultClient")
    @GetMapping("/query/customers/customer/{id}")
    Client getClientById(@PathVariable("id") String id);

    default Client getDefaultClient(String id, Exception e) {
        System.out.println("Feign Error: " + e.getMessage());
        return new Client(id, "NoName", "NoEmail", "Nophone");
    }
}
