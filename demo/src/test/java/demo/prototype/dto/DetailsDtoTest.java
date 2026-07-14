package demo.prototype.dto;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class DetailsDtoTest {

    static DetailsDto DetailsDtoForTest;

    @BeforeAll
    static void testSetup(){
        DetailsDtoTest.DetailsDtoForTest = DetailsDto.builder()
                .title("Water")
                .description("Flows")
                .downloadDate(LocalDate.of(2002, 12,3))
                .status(true)
                .build();
    }

    @Test
    void builder() {
        assertEquals("Water", DetailsDtoForTest.getTitle());
        assertEquals("Flows", DetailsDtoForTest.getDescription());
        assertEquals(LocalDate.of(2002, 12, 3), DetailsDtoForTest.getDownloadDate());
        assertTrue(DetailsDtoForTest.getStatus());
    }

    @Test
    void titleGetterSetterTest() {
        //Arrange
        DetailsDto goldTitle = new DetailsDto();

        //Act
        goldTitle.setTitle("Gold");

        //Assert
        assertEquals("Gold", goldTitle.getTitle());
    }

    @Test
    void descriptionGetterSetterTest() {
        //Arrange
        DetailsDto hotDescription = new DetailsDto();

        //Act
        hotDescription.setDescription("Hot");

        //Assert
        assertEquals("Hot", hotDescription.getDescription());
    }

    @Test
    void downloadDateGetterSetterTest() {
        //Arrange
        LocalDate rightNow = LocalDate.now();
        DetailsDto downloadDateRightNow = new DetailsDto();

        //Act
        downloadDateRightNow.setDownloadDate(rightNow);

        //Assert
        assertEquals(rightNow, downloadDateRightNow.getDownloadDate());
    }

    @Test
    void statusGetterSetterTest() {
        //Arrange
        DetailsDto falseStatus = new DetailsDto();

        //Act
        falseStatus.setStatus(false);

        //Assert
        assertFalse(falseStatus.getStatus());
    }
}