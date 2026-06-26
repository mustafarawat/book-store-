package com.mustafa.BookStore.DTO.Response;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class UserResponseDTO {
    private long id ;
    private String username;
}
