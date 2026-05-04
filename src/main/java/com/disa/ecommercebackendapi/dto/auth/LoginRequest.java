package com.disa.ecommercebackendapi.dto.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {

    @NotBlank
    @Size(max = 20)
    private String username;

    @NotBlank
    @Size(min = 6)
    private String password;
}
