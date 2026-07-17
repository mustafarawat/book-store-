package com.mustafa.BookStore.DTO.Request;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class BookRequestDTO {
    private String author;
    private String tittle;
    private String description;
    private double price;
}
