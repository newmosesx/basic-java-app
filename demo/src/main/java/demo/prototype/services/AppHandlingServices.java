package demo.prototype.services;

import demo.prototype.dto.DetailsDto;
import demo.prototype.entity.Availability;
import demo.prototype.entity.Details;
import demo.prototype.exception.ObjectNotFoundException;
import demo.prototype.repository.AvailabilityRepository;
import demo.prototype.repository.DetailsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class AppHandlingServices {
    AvailabilityRepository availabilityRepo;
    DetailsRepository detailRepo;

    public AppHandlingServices(AvailabilityRepository availabilityRepo, DetailsRepository detailRepo) {
        this.availabilityRepo = availabilityRepo;
        this.detailRepo = detailRepo;
    }

    public List<Details> getDetailsByTitle(String title){
        if (detailRepo.findByTitle(title).isPresent()){
            try{
                return detailRepo.findByTitle(title).get();
            } catch (NoSuchElementException e){
                throw new ObjectNotFoundException("NotFound");
            }
        }
        throw new ObjectNotFoundException("NotFound");
    }

    public Availability getAvailabilityById(Integer id){
        if (availabilityRepo.findById(id).isPresent()){
            try{
                return availabilityRepo.findById(id).get();
            } catch (NoSuchElementException e){
                throw new ObjectNotFoundException("NotFound");
            }
        }
        throw new ObjectNotFoundException("NotFound");
    }

    public Details saveToDetailsRepo(Details appDetails){
        return detailRepo.save(appDetails);
    }

    public void addAppDetails(DetailsDto detailsObject){
        Details appDetails = Details.builder()
                .title(detailsObject.getTitle())
                .description(detailsObject.getDescription())
                .download_date(detailsObject.getDownload_date())
                .build();

        addAppAvailability(saveToDetailsRepo(appDetails), detailsObject.getStatus());
    }

    public Availability saveToAvailabilityRepo(Availability appAvailability){
        return availabilityRepo.save(appAvailability);
    }

    public void addAppAvailability(Details details, Boolean stat){
        Availability appAvailability = Availability.builder()
                .details(details)
                .status(stat)
                .build();
        saveToAvailabilityRepo(appAvailability);
    }
}
