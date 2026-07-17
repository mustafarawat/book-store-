package com.mustafa.BookStore.Repository;

import com.mustafa.BookStore.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository <Book,Long>{
    Long id (long id );
}
