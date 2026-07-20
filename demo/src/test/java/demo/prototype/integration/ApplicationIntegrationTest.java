package demo.prototype.integration;

import demo.prototype.entity.Availability;
import demo.prototype.entity.Details;
import demo.prototype.repository.AvailabilityRepository;
import demo.prototype.repository.DetailsRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ApplicationIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    DetailsRepository detailsRepository;

    @Autowired
    AvailabilityRepository availabilityRepository;

    @AfterEach
    void cleanDatabase() {
        availabilityRepository.deleteAll();
        detailsRepository.deleteAll();
    }

    @Test
    void postDetailsPersistsToDatabase() throws Exception {
        String body = """
                {
                  "title": "Companion",
                  "description": "An app you can't delete.",
                  "downloadDate": "%s",
                  "status": true
                }
                """.formatted(LocalDate.now());

        mockMvc.perform(post("/apps/add/details")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body)
                        .header("api-key", "test-key"))
                .andExpect(status().isNoContent());

        List<Details> saved = detailsRepository.findByTitle("Companion").orElseThrow();
        assertEquals(1, saved.size());
        assertEquals("An app you can't delete.", saved.getFirst().getDescription());
    }

    @Test
    void postDetailsInvalidBodyIsRejectedAndNothingPersisted() throws Exception {
        mockMvc.perform(post("/apps/add/details")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}")
                        .header("api-key", "test-key"))
                .andExpect(status().isBadRequest());

        assertEquals(0, detailsRepository.count());
    }

    @Test
    void postThenGetFullRoundTrip() throws Exception {
        String body = """
                {
                  "title": "Brother App",
                  "description": "Track your brother everywhere.",
                  "downloadDate": "%s",
                  "status": true
                }
                """.formatted(LocalDate.now());

        mockMvc.perform(post("/apps/add/details")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body)
                        .header("api-key", "test-key"))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/apps/find/name/{item}",
                        "Brother App")
                        .header("api-key", "test-key"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true));
    }

    @Test
    void getWithUnknownEndpointReturnsBadRequest() throws Exception {
        Details details = detailsRepository.save(Details.builder()
                .title("Weather")
                .description("Yesterday's weather only.")
                .downloadDate(LocalDate.now())
                .build());

        availabilityRepository.save(Availability.builder()
                .details(details)
                .status(false)
                .build());

        mockMvc.perform(get("/apps/find/name/{item}",
                        "Weather")
                        .header("api-key", "test-key"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getUnknownTitleReturnsNotFound() throws Exception {
        mockMvc.perform(get("/apps/find/name/{item}",
                        "DoesNotExist")
                        .header("api-key", "test-key"))
                .andExpect(status().isNotFound());
    }
}