package kaspi.lab.product.service.impl;

import kaspi.lab.product.dto.request.ProductCreateRequest;
import kaspi.lab.product.dto.request.ProductUpdateRequest;
import kaspi.lab.product.dto.response.ProductResponse;
import kaspi.lab.product.entity.Product;
import kaspi.lab.product.exception.ProductNotFoundException;
import kaspi.lab.product.mapper.ProductMapper;
import kaspi.lab.product.repository.ProductRepository;
import kaspi.lab.product.service.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements IProductService {
    private final ProductRepository repository;
    private final ProductMapper productMapper;

    @Override
    public Mono<ProductResponse> createProduct(ProductCreateRequest request) {
        Product product = productMapper.toEntity(request);
        return repository.save(product).map(productMapper::toProductResponse);
    }

    @Override
    public Mono<ProductResponse> updateProduct(Long id, ProductUpdateRequest request) {
        return getOrThrow(id)
                .map(product -> {
                    productMapper.updateProduct(product, request);
                    return product;
                })
                .flatMap(repository::save)
                .map(productMapper::toProductResponse);
    }

    @Override
    public Mono<Void> deleteProduct(Long id) {
        return getOrThrow(id).then(repository.deleteById(id));
    }

    @Override
    public Flux<ProductResponse> getAllProducts() {
        return repository.findAll().map(productMapper::toProductResponse);
    }

    @Override
    public Mono<ProductResponse> getProductById(Long id) {
        return getOrThrow(id).map(productMapper::toProductResponse);
    }

    private Mono<Product> getOrThrow(Long id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new ProductNotFoundException("Product not found!")));
    }
}
