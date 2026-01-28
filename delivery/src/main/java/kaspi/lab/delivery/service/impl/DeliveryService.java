package kaspi.lab.delivery.service.impl;

import kaspi.lab.delivery.client.ProductClient;
import kaspi.lab.delivery.dto.request.DeliveryCreateRequest;
import kaspi.lab.delivery.dto.response.DeliveryResponse;
import kaspi.lab.delivery.entity.Delivery;
import kaspi.lab.delivery.exception.DeliveryNotFoundException;
import kaspi.lab.delivery.mapper.DeliveryMapper;
import kaspi.lab.delivery.repository.DeliveryRepository;
import kaspi.lab.delivery.service.IDeliveryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class DeliveryService implements IDeliveryService {

    private final DeliveryRepository repository;
    private final DeliveryMapper mapper;
    private final ProductClient productClient;

    @Override
    public Mono<DeliveryResponse> create(DeliveryCreateRequest request) {
        return productClient.getProductById(request.productId())
                .switchIfEmpty(Mono.error(new RuntimeException("Product not found")))
                .flatMap(product -> {

                    Delivery delivery = Delivery.createNew(
                            request.productId(),
                            request.address()
                    );
                    return repository.save(delivery).map(mapper::toResponse);
                });
    }

    @Override
    public Flux<DeliveryResponse> getAllDeliveries() {
        return repository.findAll().map(mapper::toResponse);
    }

    @Override
    public Mono<DeliveryResponse> getDeliveryById(Long id) {
        return getOrThrow(id).map(mapper::toResponse);
    }

    private Mono<Delivery> getOrThrow(Long id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new DeliveryNotFoundException(id)));
    }
}
