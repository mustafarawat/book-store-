package com.mustafa.BookStore.Service;

import com.mustafa.BookStore.DTO.Request.UserRequestDTO;
import com.mustafa.BookStore.DTO.Response.UserResponseDTO;

import java.util.List;

public interface UserService {
    UserResponseDTO addUser(UserRequestDTO dto);
    List<UserResponseDTO> getAllUser();
    UserResponseDTO getUserById(Long id);
    UserResponseDTO updateUser(UserRequestDTO dto , Long id);
    void deleteUser(Long id);
}
