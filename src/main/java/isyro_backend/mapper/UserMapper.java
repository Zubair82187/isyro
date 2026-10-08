package isyro_backend.mapper;


import isyro_backend.dto.authentication.LoginResponse;
import isyro_backend.dto.authentication.SignupRequest;
import isyro_backend.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(SignupRequest request);

    LoginResponse toLoginResponse(User business);
}
