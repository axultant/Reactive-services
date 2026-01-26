package kaspi.lab.report.service;

import kaspi.lab.report.model.ProductReportDto;
import reactor.core.publisher.Flux;

import java.util.List;

public interface IReportService {
    Flux<ProductReportDto> getReportByProductIds(List<Long> ids);
}
