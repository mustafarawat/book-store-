package com.mustafa.BookStore.Controller;

import com.mustafa.BookStore.DTO.Request.BookRequestDTO;
import com.mustafa.BookStore.DTO.Response.BookResponseDTO;
import com.mustafa.BookStore.Service.Implemantation.bookServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    public final bookServiceImpl service;

    public BookController(bookServiceImpl service) {
        this.service = service;
    }

    @PostMapping
    public BookResponseDTO addbook(@RequestBody  BookRequestDTO dto ){
        return service.addBook(dto);
    }

    @GetMapping
    public List<BookResponseDTO> getAllBooks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "4") int size
    ){
        return service.getAllBooks(page,size);
    }

    @GetMapping("/{id}")
    public BookResponseDTO getBookById( @PathVariable Long id){
        return service.getBookById(id);
    }

    @PutMapping("/{id}")
    public BookResponseDTO updateBook(@RequestBody BookRequestDTO dto,@PathVariable Long id){
        return service.updateBook(dto,id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){
        service.deleteBooks(id);
    }
}
