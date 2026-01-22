package kaspi.lab.product.controller;

import jakarta.validation.Valid;
import kaspi.lab.product.dto.request.ProductCreateRequest;
import kaspi.lab.product.dto.request.ProductUpdateRequest;
import kaspi.lab.product.dto.response.ProductResponse;
import kaspi.lab.product.service.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final IProductService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ProductResponse> create(@Valid @RequestBody ProductCreateRequest request) {
        return service.createProduct(request);
    }

    @GetMapping("/{id}")
    public Mono<ProductResponse> getById(@PathVariable Long id) {
        return service.getProductById(id);
    }

    @GetMapping
    public Flux<ProductResponse> getAll() {
        return service.getAllProducts();
    }

    @PutMapping("/{id}")
    public Mono<ProductResponse> update(@PathVariable Long id,
                                        @Valid @RequestBody ProductUpdateRequest request) {
        return service.updateProduct(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable Long id) {
        return service.deleteProduct(id);
    }
}
