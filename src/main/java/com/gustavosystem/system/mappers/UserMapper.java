package com.gustavosystem.system.mappers;

import com.gustavosystem.system.domain.User;
import com.gustavosystem.system.dto.UserResponse;

public class UserMapper {

    public static UserResponse toDTO(User entity){
        return new UserResponse(
                entity.getId(),
                entity.getName(),
                entity.getEmail(),
                entity.getPhone()
        );
    }
}
