package demo.prototype.services;

import demo.prototype.dto.DetailsDto;
import demo.prototype.entity.Availability;
import demo.prototype.entity.Details;
import demo.prototype.exception.ObjectNotFoundException;
import demo.prototype.repository.AvailabilityRepository;
import demo.prototype.repository.DetailsRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AppHandlingServicesTest {
 
    @Mock
    private AvailabilityRepository availabilityRepo;

    @Mock
    private DetailsRepository detailRepo;

    @InjectMocks
    private AppHandlingServices appService;

    @Test
    @Order(1)
    void getDetailsByTitle() {
        //Arrange
        Details details_one = Details.builder()
                .title("Companion")
                .description("An app you can't delete.")
                .downloadDate(LocalDate.now())
                .build();

        when(detailRepo.findByTitle(any(String.class)))
                .thenReturn(Optional.of(List.of(details_one)));

        //Act
        appService.getDetailsByTitle(details_one.getTitle());

        //Assert
        verify(detailRepo, times(1)).findByTitle(any(String.class));
    }

    @Test
    @Order(2)
    void getAvailabilityById() {
        //Arrange
        Details detailsOne = Details.builder()
                .title("Brother App")
                .description("Track your brother everywhere.")
                .downloadDate(LocalDate.now())
                .build();

        Availability availabiltyTwo = Availability.builder()
                .details(detailsOne)
                .status(true)
                .build();

        when(availabilityRepo.findById(any(Long.class)))
                .thenReturn(Optional.of(availabiltyTwo));

        //Act
        appService.getAvailabilityById(452L);

        //Assert
        verify(availabilityRepo, times(1)).findById(any(Long.class));
    }

    @Test
    void addAppDetails() {
        //Arrange
        DetailsDto details_one = DetailsDto.builder()
                .title("Terminal")
                .description("A Command Line Interface")
                .downloadDate(LocalDate.now())
                .status(false)
                .build();

        Details details_two = Details.builder()
                .title("Thermal")
                .description("Warm")
                .downloadDate(LocalDate.now())
                .build();

        when(detailRepo.save(any(Details.class)))
                .thenReturn(details_two);

        //Act
        appService.addAppDetails(details_one);

        //Assert
        Mockito.verify(detailRepo).save(any(Details.class));
    }

    @Test
    void addAppAvailability() {
        //Arrange
        Details detailsOne = Details.builder()
                .title("Brother App")
                .description("Track your brother everywhere.")
                .downloadDate(LocalDate.now())
                .build();

        Availability availabilityOne = Availability.builder()
                .details(detailsOne)
                .status(false)
                .build();

        when(availabilityRepo.save(any(Availability.class)))
                .thenReturn(availabilityOne);

        //Act
        appService.addAppAvailability(detailsOne, true);

        //Assert
        verify(availabilityRepo).save(any(Availability.class));
    }

    @Test
    void getDetailsByTitleObjectNotFoundExceptionTest() {
        assertThrows(ObjectNotFoundException.class, () -> appService.getDetailsByTitle("Historic"));
    }

    @Test
    void getDetailsByIdObjectNotFoundExceptionTest() {
        assertThrows(ObjectNotFoundException.class, () -> appService.getAvailabilityById(32L));
    }

}