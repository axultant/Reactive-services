package kaspi.lab.delivery.service;

import kaspi.lab.delivery.dto.request.DeliveryCreateRequest;
import kaspi.lab.delivery.dto.response.DeliveryResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IDeliveryService {
    Mono<DeliveryResponse> create(DeliveryCreateRequest deliveryCreateRequest);
    Flux<DeliveryResponse> getAllDeliveries();
    Mono<DeliveryResponse> getDeliveryById(Long id);
}
