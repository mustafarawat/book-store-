package com.mustafa.BookStore.Service;

import com.mustafa.BookStore.DTO.Request.BookRequestDTO;
import com.mustafa.BookStore.DTO.Response.BookResponseDTO;


import java.util.List;

public interface BookService {
    BookResponseDTO addBook(BookRequestDTO dto);
    List<BookResponseDTO> getAllBooks(int page , int size);
    BookResponseDTO getBookById(Long id );
    BookResponseDTO updateBook(BookRequestDTO dto , Long id);
     void deleteBooks(Long id);
}
