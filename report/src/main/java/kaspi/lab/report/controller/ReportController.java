package kaspi.lab.report.controller;

import kaspi.lab.report.model.ProductReportDto;
import kaspi.lab.report.service.IReportService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final IReportService reportService;
    public ReportController(IReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping
    public Flux<ProductReportDto> generateReport(@RequestParam List<Long> ids) {
        return reportService.getReportByProductIds(ids);
    }
}
