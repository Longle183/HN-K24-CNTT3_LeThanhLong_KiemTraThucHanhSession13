package com.example.test2.service;

import com.example.test2.entity.Book;
import com.example.test2.exception.BookNotFoundException;
import com.example.test2.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookService {

    private final BookRepository bookRepository;

    public List<Book> getAllBooks() {
        log.info("Lấy danh sách sách");
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        log.debug("Tìm sách với id: {}", id);

        return bookRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Không tìm thấy sách với id: {}", id);
                    return new BookNotFoundException(id);
                });
    }

    public Book createBook(Book book) {
        log.info("Thêm sách mới: {}", book.getTitle());
        return bookRepository.save(book);
    }

    public Book updateBook(Long id, Book book) {
        Book oldBook = getBookById(id);

        oldBook.setTitle(book.getTitle());
        oldBook.setAuthor(book.getAuthor());
        oldBook.setCategory(book.getCategory());
        oldBook.setQuantity(book.getQuantity());

        log.info("Cập nhật toàn bộ sách id: {}", id);
        return bookRepository.save(oldBook);
    }

    public Book patchBook(Long id, Book book) {
        Book oldBook = getBookById(id);

        if (book.getTitle() != null) {
            oldBook.setTitle(book.getTitle());
        }

        if (book.getAuthor() != null) {
            oldBook.setAuthor(book.getAuthor());
        }

        if (book.getCategory() != null) {
            oldBook.setCategory(book.getCategory());
        }

        if (book.getQuantity() != null) {
            oldBook.setQuantity(book.getQuantity());
        }

        log.info("Cập nhật một phần sách id: {}", id);
        return bookRepository.save(oldBook);
    }

    public void deleteBook(Long id) {
        Book book = getBookById(id);
        bookRepository.delete(book);
        log.info("Xóa sách id: {}", id);
    }
}
