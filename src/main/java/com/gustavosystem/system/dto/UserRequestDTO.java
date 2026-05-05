package com.gustavosystem.system.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserRequestDTO (

        @NotBlank(message = "Name is required.")
        @Size(max = 100)
        String name,

        @NotBlank(message =  "Email is required.")
        @Email(message = "Invalid email.")
        @Size(max = 150)
        String email,

        @Size(max = 20)
        @Pattern(regexp = "\\+?[0-9\\s\\-().]{7,20}", message = "Phone is invalid")

        String phone
){
}


