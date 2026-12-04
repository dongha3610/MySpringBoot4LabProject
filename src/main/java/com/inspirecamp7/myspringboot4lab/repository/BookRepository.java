package com.inspirecamp7.myspringboot4lab.repository;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    Optional<Book> findByIsbn(String isbn);   // ISBN은 하나뿐 → Optional
    List<Book> findByAuthor(String author);   // 저자는 책이 여러 권일 수 있음 → List

    boolean existsByIsbn(String isbn);        // ISBN 중복 체크
}
