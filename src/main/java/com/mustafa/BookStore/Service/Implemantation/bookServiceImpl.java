package com.mustafa.BookStore.Service.Implemantation;

import com.mustafa.BookStore.DTO.Request.BookRequestDTO;
import com.mustafa.BookStore.DTO.Response.BookResponseDTO;
import com.mustafa.BookStore.Entity.Book;
import com.mustafa.BookStore.Mapper.BooksMapper;
import com.mustafa.BookStore.Repository.BookRepository;
import com.mustafa.BookStore.Service.BookService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class bookServiceImpl implements BookService {
    private final BookRepository repo;

    public bookServiceImpl(BookRepository repo) {
        this.repo = repo;
    }

    @Override
    public BookResponseDTO addBook(BookRequestDTO dto) {
        Book book = BooksMapper.toEntity(dto);
        Book savedBooks = repo.save(book);
        return BooksMapper.toDTO(savedBooks);
    }

    @Override
    public List<BookResponseDTO> getAllBooks(int page , int size ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Book> record = repo.findAll(pageable);
        return record
                .stream()
                .map(BooksMapper::toDTO)
                .toList();
    }

    @Override
    public BookResponseDTO getBookById(Long id) {
        Book books = repo.findById(id).orElseThrow(
                ()-> new RuntimeException("id not found !!")
        );
        return BooksMapper.toDTO(books);
    }

    @Override
    public BookResponseDTO updateBook(BookRequestDTO dto, Long id) {
        Book books = repo.findById(id).orElseThrow(
                ()-> new RuntimeException(" id not found !!")
        );
        books.setAuthor(dto.getAuthor());
        books.setDescription(dto.getDescription());
        books.setTittle(dto.getTittle());
        books.setPrice(dto.getPrice());
        Book savedBooks = repo.save(books);
        return BooksMapper.toDTO(books);
    }

    @Override
    public void deleteBooks(Long id) {
        repo.deleteById(id);
    }
}
