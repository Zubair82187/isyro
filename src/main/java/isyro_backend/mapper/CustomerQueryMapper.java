package isyro_backend.mapper;

import isyro_backend.dto.customer.CustomerQueryRequest;
import isyro_backend.dto.customer.CustomerQueryResponse;
import isyro_backend.entity.CustomerQuery;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {ProductMapper.class})
public interface CustomerQueryMapper {
    @Mapping(target = "product", ignore = true)
    CustomerQuery toCustomerQuery(CustomerQueryRequest request);

    CustomerQueryResponse toCustomerQueryResponse(CustomerQuery customerQuery);
}
