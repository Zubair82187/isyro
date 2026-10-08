package isyro_backend.mapper;

import isyro_backend.dto.business.BusinessRequest;
import isyro_backend.dto.business.BusinessResponse;
import isyro_backend.entity.Business;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface BusinessMapper {

    Business toBusiness(BusinessRequest businessRequest);

    BusinessResponse toBusinessResponse(Business business);

    void updateBusiness(BusinessRequest businessRequest, @MappingTarget Business business);
}
