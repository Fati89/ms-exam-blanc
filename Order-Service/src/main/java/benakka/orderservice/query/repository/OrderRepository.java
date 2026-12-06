package benakka.orderservice.query.repository;

import benakka.orderservice.query.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {
}