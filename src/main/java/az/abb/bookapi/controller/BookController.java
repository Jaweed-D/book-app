package az.abb.bookapi.controller;


import az.abb.bookapi.model.dto.BookDTO;
import java.util.List;

import az.abb.bookapi.service.BookService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/all")
    public List<BookDTO> getAllBooks(){
        return bookService.getAllBooks();

    }

    @GetMapping("/id")
    public BookDTO getBookById(@RequestParam("id") Integer id){
        return bookService.getBookById(id);
    }

    @PostMapping("/save")
    public void saveBookData(@RequestBody BookDTO book){
        bookService.saveBook(book);
    }

    @PutMapping("/update")
    public void updateBookData(@RequestBody BookDTO book){
        bookService.updateBook(book);

    }

    @DeleteMapping("/delete")
    public void deleteBook(Integer id){
        bookService.deleteById(id);
    }




}
