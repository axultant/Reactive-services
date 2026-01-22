package kaspi.lab.delivery.controller;

import jakarta.validation.Valid;
import kaspi.lab.delivery.dto.request.DeliveryCreateRequest;
import kaspi.lab.delivery.dto.response.DeliveryResponse;
import kaspi.lab.delivery.service.IDeliveryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/deliveries")
@RequiredArgsConstructor
public class DeliveryController {
    private final IDeliveryService deliveryService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<DeliveryResponse> create(@Valid @RequestBody DeliveryCreateRequest request) {
        return deliveryService.create(request);
    }

    @GetMapping
    public Flux<DeliveryResponse> getAll() {
        return deliveryService.getAllDeliveries();
    }

    @GetMapping("/{id}")
    public Mono<DeliveryResponse> getById(@PathVariable Long id) {
        return deliveryService.getDeliveryById(id);
    }
}
