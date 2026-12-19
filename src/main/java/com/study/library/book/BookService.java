package com.study.library.book;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book register(BookCreateRequest request) {
        return bookRepository.save(request.title(), request.author());
    }

    public Book getBook(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("책이 없습니다. id = " + id));
    }

    public List<Book> getBooks() {
        return bookRepository.findAll();
    }

}
