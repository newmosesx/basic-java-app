package demo.prototype.entity;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class AvailabilityTest {
    static Availability availability;
    static Details details;

    @BeforeAll
    static void setUp(){
        AvailabilityTest.details = Details.builder()
                .title("Weather")
                .description("Yesterday's weather only.")
                .download_date(LocalDate.parse("2007-12-03"))
                .build();

        AvailabilityTest.availability = Availability.builder()
                .details(details)
                .status(false)
                .build();
    }

    @Test
    void getDetails() {
        assertEquals(details, availability.getDetails());
    }

    @Test
    void getStatus() {
        assertFalse(availability.getStatus());
    }

    @Test
    void buildTest() {
        assertEquals(details, availability.getDetails());
        assertFalse(availability.getStatus());
    }
}