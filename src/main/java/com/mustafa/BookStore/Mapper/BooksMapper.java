package com.mustafa.BookStore.Mapper;

import com.mustafa.BookStore.DTO.Request.BookRequestDTO;
import com.mustafa.BookStore.DTO.Response.BookResponseDTO;
import com.mustafa.BookStore.Entity.Book;

public class BooksMapper {
    public static BookResponseDTO toDTO(Book books){
        BookResponseDTO dto = new BookResponseDTO();
        dto.setId(books.getId());
        dto.setAuthor(books.getAuthor());
        dto.setDescription(books.getDescription());
        dto.setTittle(books.getTittle());
        dto.setPrice(dto.getPrice());
        return dto;
    }

    public static Book toEntity(BookRequestDTO dto){
        Book books = new Book();
        books.setAuthor(dto.getAuthor());
        books.setDescription(dto.getDescription());
        books.setTittle(dto.getTittle());
        books.setPrice(dto.getPrice());
        return books;
    }
}
