package isyro_backend.mapper;


import isyro_backend.dto.authentication.LoginResponse;
import isyro_backend.dto.authentication.UserSignupRequest;
import isyro_backend.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    LoginResponse toLoginResponse(User business);
    User toUser(UserSignupRequest request);
}
