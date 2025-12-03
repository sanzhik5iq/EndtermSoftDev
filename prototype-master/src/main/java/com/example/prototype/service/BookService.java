package com.example.prototype.service;

import com.example.prototype.dto.BookDTO;

import java.util.List;

public interface BookService {
    List<BookDTO> getAll();
    BookDTO getById(Long id);
    BookDTO create(BookDTO bookDTODTO);
    BookDTO update(Long id, BookDTO bookDTO);
    void delete(Long id);
}
