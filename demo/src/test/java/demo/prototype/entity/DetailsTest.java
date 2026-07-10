package demo.prototype.entity;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;


class DetailsTest {
    static Details details;

    @BeforeAll
    static void setUp(){

        DetailsTest.details = Details.builder()
                .title("Tomorrow")
                .description("Yesterday")
                .download_date(LocalDate.parse("2007-12-03"))
                .build();
    }

    @Test
    void buildTest() {

        // Act+ Assert
        assertEquals(LocalDate.of(2007, 12, 3), details.getDownload_date());
        assertEquals("Yesterday", details.getDescription());
        assertEquals("Tomorrow", details.getTitle());
    }

    @Test
    void getTitle() {
        // Act+ Assert
        assertEquals("Tomorrow", details.getTitle());

    }

    @Test
    void getDescription() {
        // Act+ Assert
        assertEquals("Yesterday", details.getDescription());
    }

    @Test
    void getDownload_date() {
        // Act+ Assert
        assertEquals(LocalDate.of(2007,12, 3), details.getDownload_date());
    }
}