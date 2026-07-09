package demo.prototype.services;

import demo.prototype.dto.DetailsDto;
import demo.prototype.entity.Availability;
import demo.prototype.entity.Details;
import demo.prototype.repository.AvailabilityRepository;
import demo.prototype.repository.DetailsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppHandlingServices {
    AvailabilityRepository availabilityRepo;
    DetailsRepository detailRepo;


    public List<Details> getDetailsByTitle(String title){
        return detailRepo.findByTitle(title);
    }

    public List<Availability> getAvailabilityByTitle(String title){
        return availabilityRepo.findByTitle(title);
    }

    public void addAppDetails(DetailsDto detailsObject){
        Details appDetails = Details.builder()
                .title(detailsObject.getTitle())
                .description(detailsObject.getDescription())
                .download_date(detailsObject.getDownload_date())
                .build();

        detailRepo.save(appDetails);
        addAppAvailability(detailsObject);
    }

    public void addAppAvailability(DetailsDto availabilityObject){
        Availability appAvailability = Availability.builder()
                .status(availabilityObject.getStatus())
                .build();
        availabilityRepo.save(appAvailability);
    }
}
