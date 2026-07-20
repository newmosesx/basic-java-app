package demo.prototype.controller;

import demo.prototype.dto.DetailsDto;
import demo.prototype.entity.Availability;
import demo.prototype.entity.Details;
import demo.prototype.interceptor.ApiKeyInterceptor;
import demo.prototype.services.AppHandlingServices;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ApplicationController.class)
class ApplicationControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    AppHandlingServices appHServices;

    @Test
    void findAppInformationAvailabilityMode_returnsOk() throws Exception {
        // Mock the entities so we don't depend on their constructors/setters
        Details details = mock(Details.class);
        when(details.getId()).thenReturn(1L);

        Availability availability = mock(Availability.class);

        when(appHServices.getDetailsByTitle("myApp")).thenReturn(List.of(details));
        when(appHServices.getAvailabilityById(1L)).thenReturn(availability);

        mockMvc.perform(get("/apps/find/name/{item}",
                        "myApp")
                        .header("api-key", "test-key"))
                .andExpect(status().isOk());

        verify(appHServices).getDetailsByTitle("myApp");
        verify(appHServices).getAvailabilityById(1L);
    }

    @Test
    void findAppInformationModeIsCaseInsensitive() throws Exception {
        Details details = mock(Details.class);
        when(details.getId()).thenReturn(2L);

        when(appHServices.getDetailsByTitle("myApp")).thenReturn(List.of(details));
        when(appHServices.getAvailabilityById(2L)).thenReturn(mock(Availability.class));

        mockMvc.perform(get("/apps/find/name/{item}",
                        "myApp")
                        .header("api-key", "test-key"))
                .andExpect(status().isOk());
    }

    @Test
    void findAppInformationUnknownModeReturnsBadRequest() throws Exception {
        when(appHServices.getDetailsByTitle("myApp")).thenReturn(List.of());

        mockMvc.perform(get("/apps/find/name/{item}",
                        "myApp")
                        .header("api-key", "test-key"))
                .andExpect(status().isBadRequest());

        verify(appHServices, never()).getAvailabilityById(anyLong());
    }

    @Test
    void addAppInformationValidBodyReturnsNoContent() throws Exception {
        LocalDate downloadDate = LocalDate.now();

        String body = """
                {
                  "title": "myApp",
                  "description": "some description",
                  "downloadDate": "%s",
                  "status": true
                }
                """.formatted(downloadDate);

        mockMvc.perform(post("/apps/add/details")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body)
                        .header("api-key", "test-key"))
                .andExpect(status().isNoContent());

        verify(appHServices).addAppDetails(any(DetailsDto.class));
    }

    @Test
    void addAppInformationInvalidBodyReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/apps/add/details")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}")
                        .header("api-key", "test-key"))
                .andExpect(status().isBadRequest());

        verify(appHServices, never()).addAppDetails(any());
    }
}