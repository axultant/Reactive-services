package kaspi.lab.report.service.impl;

import kaspi.lab.report.config.DeliveryClient;
import kaspi.lab.report.config.ProductClient;
import kaspi.lab.report.model.DeliveryResponse;
import kaspi.lab.report.model.ProductReportDto;
import kaspi.lab.report.model.ProductResponse;
import kaspi.lab.report.service.IReportService;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReportService implements IReportService {
    private final ProductClient productClient;
    private final DeliveryClient deliveryClient;

    public ReportService(ProductClient productClient, DeliveryClient deliveryClient) {
        this.productClient = productClient;
        this.deliveryClient = deliveryClient;
    }

    @Override
    public Flux<ProductReportDto> getReportByProductIds(List<Long> ids) {
        return Mono.zip(
                productClient.fetchProducts(ids).collectList(),
                deliveryClient.fetchDeliveries(ids).collectList()
        ).flatMapMany(tuple -> {
            List<ProductResponse> products = tuple.getT1();
            List<DeliveryResponse> deliveries = tuple.getT2();

        var deliveryMap = deliveries.stream()
                .collect(Collectors.toMap(DeliveryResponse::productId, DeliveryResponse::status));

        return Flux.fromIterable(products)
                .map(p -> new ProductReportDto(
                        p.name(),
                        deliveryMap.getOrDefault(p.id(), "Unknown")
                ));
        });
    }
}
