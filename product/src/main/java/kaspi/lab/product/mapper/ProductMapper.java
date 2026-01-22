package kaspi.lab.product.mapper;

import kaspi.lab.product.dto.request.ProductCreateRequest;
import kaspi.lab.product.dto.request.ProductUpdateRequest;
import kaspi.lab.product.dto.response.ProductResponse;
import kaspi.lab.product.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductResponse toProductResponse(Product product);

    void updateProduct(@MappingTarget Product product, ProductUpdateRequest request);

    Product toEntity(ProductCreateRequest request);
}
