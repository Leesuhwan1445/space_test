package com.Test.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;



@Data
public class Product {

    @NotEmpty(message = "이메일은 필수")
    private String email;

    @NotEmpty(message = "비밀번호는 필수")
    private String password;

    @NotEmpty(message = "이름은 필수")
    private String name;
}
