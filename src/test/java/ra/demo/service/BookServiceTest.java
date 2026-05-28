package ra.demo.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ra.demo.exception.BookNotFound;
import ra.demo.model.dto.request.BookDTO;
import ra.demo.model.entity.Book;
import ra.demo.repository.BookResporitory;
import ra.demo.service.impl.BookServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
public class BookServiceTest {

    @Mock
    private BookResporitory bookResporitory;

    @InjectMocks
    private BookServiceImpl bookService;

    private Book book1;
    private Book book2;

    @BeforeEach
    public void setUp() {
        book1 = new Book();
        book1.setId(1L);
        book1.setTitle("Book 1");
        book1.setAuthor("Author 1");
        book1.setCategory("Category 1");
        book1.setQuantity(10);
        book2 = new Book();
        book2.setId(2L);
        book2.setTitle("Book 2");
        book2.setAuthor("Author 2");
        book2.setCategory("Category 2");
        book2.setQuantity(20);
    }

    @Test
    @DisplayName("Lay danh sach tat ca sach")
    public void testGetAllBooks_returnList() {
        when(bookResporitory.findAll()).thenReturn(List.of(book1, book2));
        var result = bookService.getBooks();
        assertEquals(2, result.size());
    }

    @Test
    @DisplayName("Lay sach theo id thanh cong")
    public void testGetBookById_Found() {
        when(bookResporitory.findById(1L)).thenReturn(Optional.of(book1));
        var result = bookService.getBookById(1L);
        assertEquals("Book 1", result.getTitle());
    }

    @Test
    @DisplayName("Lay sach theo id that bai")
    public void testGetBookById_NotFound() {
        when(bookResporitory.findById(1L)).thenReturn(Optional.empty());
        assertThrows(BookNotFound.class, () -> bookService.getBookById(1L));
    }
}
