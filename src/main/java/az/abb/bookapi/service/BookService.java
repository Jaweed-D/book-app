package az.abb.bookapi.service;

import az.abb.bookapi.model.dto.BookDTO;

import java.util.List;

public interface BookService {

    List<BookDTO> getAllBooks();

    BookDTO getBookById(Integer id);

    void saveBook(BookDTO book);

    void updateBook(BookDTO book);

    void deleteById(Integer id);
}
