package isyro_backend.mapper;

import isyro_backend.dto.product.ProductRequest;
import isyro_backend.dto.product.ProductResponse;
import isyro_backend.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    Product toProduct(ProductRequest request);

    @Mapping(target = "businessId", source = "business.id")
    ProductResponse toProductResponse(Product product);

    void updateProduct(ProductRequest request, @MappingTarget Product product);
}
