package com.example.test2.exception;

public class BookNotFoundException extends RuntimeException {

    public BookNotFoundException(Long id) {
        super("Không tìm thấy sách có id = " + id);
    }
}
