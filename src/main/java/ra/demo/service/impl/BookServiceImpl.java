package ra.demo.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ra.demo.exception.BookNotFound;
import ra.demo.model.dto.request.BookDTO;
import ra.demo.model.entity.Book;
import ra.demo.repository.BookResporitory;
import ra.demo.service.BookService;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookServiceImpl implements BookService {
    private final BookResporitory bookResporitory;

    @Override
    public List<Book> getBooks() {
        log.debug("Get all books request");

        List<Book> books = bookResporitory.findAll();
        log.info("Get all books response success| Total = {}", books.size());
        return books;
    }

    @Override
    public Book getBookById(Long id) {
        log.debug("Get book by id request| id = {}", id);

        Book book = bookResporitory.findById(id).orElseThrow(()->{
            log.error("Book not found with id = {}", id);
            return new BookNotFound("Không tồn tại sách có mã " + id);
        });
        log.info("Get book by id response success| id = {}", id);
        return book;
    }

    @Override
    public Book insertBook(BookDTO bookDTO) {
        log.debug("Insert book request| title = {}", bookDTO.getTitle());
        Book book = Book.builder()
                .title(bookDTO.getTitle())
                .author(bookDTO.getAuthor())
                .category(bookDTO.getCategory())
                .quantity(bookDTO.getQuantity())
                .build();
        log.info("Insert book response success| title = {}", bookDTO.getTitle());
        return bookResporitory.save(book);
    }

    @Override
    public Book updateBook(Long id, BookDTO bookDTO) {
        log.debug("Update book request| id = {}", id);
        bookResporitory.findById(id)
                .orElseThrow(()-> {
                    log.error("Book not found with id = {}", id);
                    return new BookNotFound("Không tồn tại sách có mã "+id);
                });
        Book book = Book.builder()
                .id(id)
                .title(bookDTO.getTitle())
                .author(bookDTO.getAuthor())
                .category(bookDTO.getCategory())
                .quantity(bookDTO.getQuantity())
                .build();

        Book updateBook = bookResporitory.save(book);
        log.info("Update book response success| id = {}", id);
        return updateBook;
    }

    @Override
    public boolean deleteBook(Long id) {
        log.debug("Delete book request| id = {}", id);
        bookResporitory.findById(id).orElseThrow(()->{
            log.error("Book not found with id = {}", id);
            return new BookNotFound("Không tồn tại sách có mã "+id);
        });
        bookResporitory.deleteById(id);
        log.info("Delete book response success| id = {}", id);
        return true;
    }

    @Override
    public Book updatePartialBook(Long id, BookDTO bookDTO) {
        log.debug("Update partial book request| id = {}", id);
        Book book = bookResporitory.findById(id).orElseThrow(() ->{
            log.error("Book not found with id = {}", id);
            return new BookNotFound("Không tồn tại sách có mã "+id);
        });
        if(!bookDTO.getTitle().isBlank()){
            book.setTitle(bookDTO.getTitle());
        }
        if(!bookDTO.getAuthor().isBlank()){
            book.setAuthor(bookDTO.getAuthor());
        }
        if(!bookDTO.getCategory().isBlank()){
            book.setCategory(bookDTO.getCategory());
        }
        if(bookDTO.getQuantity()!=null && bookDTO.getQuantity()>=0){
            book.setQuantity(bookDTO.getQuantity());
        }
        Book updateBook = bookResporitory.save(book);
        log.info("Update partial book response success| id = {}", id);
        return updateBook;
    }
}
