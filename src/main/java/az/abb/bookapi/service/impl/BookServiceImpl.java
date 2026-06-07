package az.abb.bookapi.service.impl;


import az.abb.bookapi.model.BookEntity;
import az.abb.bookapi.model.dto.BookDTO;
import az.abb.bookapi.repository.BookRepository;
import az.abb.bookapi.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@RequiredArgsConstructor
@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    @Override
    public List<BookDTO> getAllBooks() {
        return mapBooksToDtoList();
    }

    @Override
    public BookDTO getBookById(Integer id) {
        var book = bookRepository.findBookEntityById(id)
                .orElse(BookEntity.builder().build());
        return BookDTO.builder()
                .id(book.getId())
                .name(book.getName())
                .build();
    }

    @Override
    public void saveBook(BookDTO book) {
        bookRepository.save(BookEntity.builder()
                .id(book.id())
                .name(book.name())
                .build());
    }

    @Override
    public void updateBook(BookDTO book) {
        var forUpdate=bookRepository.findById(book.id())
            .orElseThrow(()-> new NoSuchElementException("data not fount"));
        forUpdate.setName(book.name());
        bookRepository.save(forUpdate);

    }

    @Override
    public void deleteById(Integer id) {
        bookRepository.deleteById(id);
    }

    private List<BookDTO> mapBooksToDtoList(){
        List<BookEntity> entities = bookRepository.findAll();
        return entities.stream()
                .map(entity -> BookDTO.builder()
                        .id(entity.getId())
                        .name(entity.getName())
                        .build()
                )
                .toList();

   }



}
