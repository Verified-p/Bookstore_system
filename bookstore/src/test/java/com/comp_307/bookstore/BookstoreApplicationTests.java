package com.comp_307.bookstore;

import com.comp_307.bookstore.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

@SpringBootTest
class BookstoreApplicationTests {

    // Mock the repository so Spring Boot can start without a database
    @MockBean
    private BookRepository bookRepository;

    @Test
    void contextLoads() {
        // This test will pass if the Spring context loads successfully
    }
}