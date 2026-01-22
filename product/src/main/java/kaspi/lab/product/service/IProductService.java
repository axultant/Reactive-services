package kaspi.lab.product.service;

import kaspi.lab.product.dto.request.ProductCreateRequest;
import kaspi.lab.product.dto.request.ProductUpdateRequest;
import kaspi.lab.product.dto.response.ProductResponse;
import kaspi.lab.product.entity.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IProductService {
    Mono<ProductResponse> createProduct(ProductCreateRequest request);
    Mono<ProductResponse> updateProduct(Long id, ProductUpdateRequest request);
    Mono<Void> deleteProduct(Long id);
    Flux<ProductResponse> getAllProducts();
    Mono<ProductResponse> getProductById(Long id);
}
