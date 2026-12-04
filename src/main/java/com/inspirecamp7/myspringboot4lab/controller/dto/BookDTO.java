package com.inspirecamp7.myspringboot4lab.controller.dto;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

public class BookDTO {
    //도서 생성(등록) 요청 데이터를 저장하는 Static Inner 클래스
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookCreateRequest {
        @NotBlank(message = "Book title is required")
        @Size(max = 100, message = "Book title cannot exceed 100 characters")
        private String title;

        @NotBlank(message = "Author is required")
        @Size(max = 50, message = "Author cannot exceed 50 characters")
        private String author;

        @NotBlank(message = "ISBN is required")
        @Size(max = 20, message = "ISBN cannot exceed 20 characters")
        private String isbn;

        private LocalDate publishDate;

        private Integer price;
    }//BookDTO.BookCreateRequest

    //도서 수정 요청 데이터를 저장하는 Static Inner 클래스
    //제목, 저자, 가격, 출판일자만 수정 (값이 있는 필드만 수정하므로 @NotBlank 는 사용하지 않음)
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookUpdateRequest {
        @Size(max = 100, message = "Book title cannot exceed 100 characters")
        private String title;

        @Size(max = 50, message = "Author cannot exceed 50 characters")
        private String author;

        private LocalDate publishDate;

        private Integer price;
    }//BookDTO.BookUpdateRequest

    //응답(Response)데이터를 저장하는 Static Inner 클래스
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookResponse {
        private Long id;
        private String title;
        private String author;
        private String isbn;
        private LocalDate publishDate;
        private Integer price;

        public static BookResponse fromEntity(Book book) {
            return BookResponse.builder() //BookDTO.BookResponseBuilder
                    .id(book.getId())
                    .title(book.getTitle())
                    .author(book.getAuthor())
                    .isbn(book.getIsbn())
                    .publishDate(book.getPublishDate())
                    .price(book.getPrice())
                    .build(); //BookDTO.BookResponse
        }
    }//BookDTO.BookResponse
}
