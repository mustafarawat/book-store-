package com.mustafa.BookStore.Service.Implemantation;

import com.mustafa.BookStore.DTO.Request.UserRequestDTO;
import com.mustafa.BookStore.DTO.Response.UserResponseDTO;
import com.mustafa.BookStore.Entity.User;
import com.mustafa.BookStore.Mapper.UserMapper;
import com.mustafa.BookStore.Repository.UserRepository;
import com.mustafa.BookStore.Service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class userServiceImpl implements UserService {

    private final UserRepository repo;

    public userServiceImpl(UserRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserResponseDTO addUser(UserRequestDTO dto) {
        User user = UserMapper.toEntity(dto);
        User savedUser = repo.save(user);
        return UserMapper.toDTO(savedUser);
    }

    @Override
    public List<UserResponseDTO> getAllUser() {
        return repo.findAll()
                .stream()
                .map(UserMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponseDTO getUserById(Long id) {
        User user = repo.findById(id).orElseThrow(
                ()-> new RuntimeException("user not found by this id "+id)
        );
        return UserMapper.toDTO(user);
    }

    @Override
    public UserResponseDTO updateUser(UserRequestDTO dto , Long id ) {
        User user = repo.findById(id).orElseThrow(
                ()-> new RuntimeException("user not found by id "+id)
        );
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());
        User savedUser = repo.save(user);
        return UserMapper.toDTO(savedUser);
    }

    @Override
    public void deleteUser(Long id) {
        repo.deleteById(id);
    }
}
