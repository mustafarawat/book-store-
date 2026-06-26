package com.mustafa.BookStore.Repository;

import com.mustafa.BookStore.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long>{
Long id(long id);
}
