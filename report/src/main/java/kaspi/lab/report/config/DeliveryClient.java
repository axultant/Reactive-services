package kaspi.lab.report.config;

import kaspi.lab.report.model.DeliveryResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import java.util.List;

@Component
public class DeliveryClient {
    private final WebClient webClient;

    public DeliveryClient(WebClient deliveryWebClient) {
        this.webClient = deliveryWebClient;
    }

    public Flux<DeliveryResponse> fetchDeliveries(List<Long> productIds) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/deliveries")
                        .queryParam("productIds", String.join(",", productIds.stream().map(String::valueOf).toList()))
                        .build()
                )
                .retrieve()
                .bodyToFlux(DeliveryResponse.class)
                .onErrorResume(ex -> Flux.empty())
                ;

    }
}
