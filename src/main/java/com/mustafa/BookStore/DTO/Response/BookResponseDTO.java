package com.mustafa.BookStore.DTO.Response;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class BookResponseDTO {
    private Long id;
    private String author;
    private String tittle;
    private String description;
    private double price;
}
