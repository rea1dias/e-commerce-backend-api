package com.disa.ecommercebackendapi.mapper;

import com.disa.ecommercebackendapi.domain.User;
import com.disa.ecommercebackendapi.dto.auth.RegisterRequest;
import com.disa.ecommercebackendapi.dto.auth.RegisterResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", expression = "java(com.disa.ecommercebackendapi.enums.Role.USER)")
    @Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now())")
    @Mapping(target = "cart", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "orders", ignore = true)
    User toEntity(RegisterRequest request);

    RegisterResponse toResponse(User user);

}
