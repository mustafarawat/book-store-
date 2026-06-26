package com.mustafa.BookStore.DTO.Request;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class UserRequestDTO {
    private String username;
    private String password;
}
