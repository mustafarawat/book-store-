package com.mustafa.BookStore.Mapper;

import com.mustafa.BookStore.DTO.Request.UserRequestDTO;
import com.mustafa.BookStore.DTO.Response.UserResponseDTO;
import com.mustafa.BookStore.Entity.User;

public class UserMapper {
    public static UserResponseDTO toDTO(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        return dto;
    }

    public static User toEntity(UserRequestDTO dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());
        return user;
    }
}
