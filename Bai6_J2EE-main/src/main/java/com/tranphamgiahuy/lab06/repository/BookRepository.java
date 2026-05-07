package com.tranphamgiahuy.lab06.repository;

import com.tranphamgiahuy.lab06.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
}
