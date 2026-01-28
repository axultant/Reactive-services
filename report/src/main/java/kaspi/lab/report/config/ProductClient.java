package kaspi.lab.report.config;

import kaspi.lab.report.model.ProductResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import java.util.List;

@Component
public class ProductClient {
    private final WebClient webClient;

    public ProductClient(WebClient productWebClient) {
        this.webClient = productWebClient;
    }

    public Flux<ProductResponse> fetchProducts(List<Long> ids) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/products")
                        .queryParam("ids", String.join(",", ids.stream().map(String::valueOf).toList()))
                        .build()
                ).retrieve().bodyToFlux(ProductResponse.class)
                .onErrorResume(ex -> Flux.empty())
                ;
    }
}
