package com.inspirecamp7.myspringboot4lab.controller;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import com.inspirecamp7.myspringboot4lab.exception.BusinessException;
import com.inspirecamp7.myspringboot4lab.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookRestController {

    private final BookRepository bookRepository;

    // POST /api/books : 새 도서 등록
    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody Book book) {
        Book savedBook = bookRepository.save(book);
        // 201 Created
        return new ResponseEntity<>(savedBook, HttpStatus.CREATED);
    }

    // GET /api/books : 모든 도서 조회
    @GetMapping
    public List<Book> getBooks() {
        return bookRepository.findAll();
    }

    // GET /api/books/{id} : ID로 특정 도서 조회
    // 404 처리 방법 1) Optional의 map() / orElse() 사용
    @GetMapping("/{id}")
    public ResponseEntity<Book> getUserById(@PathVariable Long id) {
        return bookRepository.findById(id)
                // 있으면 : Book -> ResponseEntity<Book> (200 OK)
                .map(book -> ResponseEntity.ok(book))
                // 없으면 : 404 Not Found
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/books/isbn/{isbn}/ : ISBN으로 도서 조회
    // 404 처리 방법 2) BusinessException + ErrorObject + DefaultExceptionAdvice 사용
    @GetMapping("/isbn/{isbn}/")
    public Book getUserByIsbn(@PathVariable String isbn) {
        return bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new BusinessException("Book Not Found", HttpStatus.NOT_FOUND));
    }

    // PUT /api/books/{id} : 도서 정보 수정 (전체 수정)
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book bookDetail) {
        Book book = getBookOrThrow(id);
        book.setTitle(bookDetail.getTitle());
        book.setAuthor(bookDetail.getAuthor());
        book.setIsbn(bookDetail.getIsbn());
        book.setPrice(bookDetail.getPrice());
        book.setPublishDate(bookDetail.getPublishDate());
        return bookRepository.save(book);
    }

    // DELETE /api/books/{id} : 도서 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Long id) {
        Book book = getBookOrThrow(id);
        bookRepository.delete(book);
        return ResponseEntity.ok("Book이 삭제되었습니다. id = " + id);
    }

    // id로 Book을 찾고, 없으면 404 예외를 던지는 공통 메서드
    private Book getBookOrThrow(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Book Not Found", HttpStatus.NOT_FOUND));
    }
}
