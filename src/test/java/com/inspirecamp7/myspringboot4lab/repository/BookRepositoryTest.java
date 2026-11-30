package com.inspirecamp7.myspringboot4lab.repository;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional   // 테스트가 끝나면 DB를 원래대로 되돌림
class BookRepositoryTest {

    @Autowired
    BookRepository bookRepository;

    // 각 테스트 전에 문제에 나온 책 2권을 넣어 둔다
    @BeforeEach
    void setUp() {
        bookRepository.save(newBook("스프링 부트 입문", "홍길동", "9788956746425", 30000, LocalDate.of(2025, 5, 7)));
        bookRepository.save(newBook("JPA 프로그래밍", "박둘리", "9788956746432", 35000, LocalDate.of(2025, 4, 30)));
    }

    // 1. 도서 등록
    @Test
    void testCreateBook() {
        Book book = newBook("자바의 정석", "남궁성", "9788994492032", 30000, LocalDate.of(2016, 1, 27));

        Book savedBook = bookRepository.save(book);

        assertThat(savedBook.getId()).isNotNull();                // DB가 번호를 붙여 줌
        assertThat(savedBook.getTitle()).isEqualTo("자바의 정석");
    }

    // 2. ISBN으로 도서 조회
    @Test
    void testFindByIsbn() {
        Book book = bookRepository.findByIsbn("9788956746425")
                .orElseThrow(() -> new RuntimeException("Book Not Found"));

        assertThat(book.getTitle()).isEqualTo("스프링 부트 입문");
        assertThat(book.getAuthor()).isEqualTo("홍길동");
    }

    // 3. 저자명으로 도서 목록 조회
    @Test
    void testFindByAuthor() {
        List<Book> books = bookRepository.findByAuthor("박둘리");

        assertThat(books).hasSize(1);
        assertThat(books.get(0).getTitle()).isEqualTo("JPA 프로그래밍");
    }

    // 4. 도서 정보 수정
    @Test
    void testUpdateBook() {
        Book book = bookRepository.findByIsbn("9788956746432")       // ① 찾아오기 (id 있음)
                .orElseThrow(() -> new RuntimeException("Book Not Found"));

        book.setPrice(38000);                                         // ② 값 바꾸기
        bookRepository.save(book);                                    // ③ 저장 → update

        Book updatedBook = bookRepository.findByIsbn("9788956746432").orElseThrow();
        assertThat(updatedBook.getPrice()).isEqualTo(38000);
    }

    // 5. 도서 삭제
    @Test
    void testDeleteBook() {
        Book book = bookRepository.findByIsbn("9788956746425")
                .orElseThrow(() -> new RuntimeException("Book Not Found"));

        bookRepository.delete(book);

        Optional<Book> deletedBook = bookRepository.findByIsbn("9788956746425");
        assertThat(deletedBook).isEmpty();                            // 빈 봉투 = 삭제됨
    }

    // 책 객체를 만드는 도우미 메서드
    private Book newBook(String title, String author, String isbn, int price, LocalDate publishDate) {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setIsbn(isbn);
        book.setPrice(price);
        book.setPublishDate(publishDate);
        return book;
    }
}
