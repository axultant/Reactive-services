package kaspi.lab.delivery.repository;

import kaspi.lab.delivery.entity.Delivery;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;


public interface DeliveryRepository extends ReactiveCrudRepository<Delivery, Long> {
}
