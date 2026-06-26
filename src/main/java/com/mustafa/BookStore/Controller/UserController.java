package com.mustafa.BookStore.Controller;

import com.mustafa.BookStore.DTO.Request.UserRequestDTO;
import com.mustafa.BookStore.DTO.Response.UserResponseDTO;
import com.mustafa.BookStore.Service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/users")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public UserResponseDTO addUser( @RequestBody UserRequestDTO dto){
        return service.addUser(dto);
    }

    @GetMapping
    public List<UserResponseDTO> getAllUser(){
        return service.getAllUser();
    }

    @GetMapping("/{id}")
    public UserResponseDTO getUserByid( @PathVariable Long id){
        return service.getUserById(id);
    }

    @PutMapping("/{id}")
    public UserResponseDTO updateUser( @RequestBody UserRequestDTO dto , @PathVariable Long id ){
        return service.updateUser(dto,id);
    }

    @DeleteMapping("{id}")
    public void deleteUser(@PathVariable Long id){
        service.deleteUser(id);
    }
}
