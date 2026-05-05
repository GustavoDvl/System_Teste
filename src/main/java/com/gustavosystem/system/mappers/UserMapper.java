package com.gustavosystem.system.mappers;

import com.gustavosystem.system.domain.User;
import com.gustavosystem.system.dto.UserResponseDTO;

public class UserMapper {

    public static UserResponseDTO toDTO(User entity){
        return new UserResponseDTO(
                entity.getId(),
                entity.getName(),
                entity.getEmail(),
                entity.getPhone()
        );
    }
}
