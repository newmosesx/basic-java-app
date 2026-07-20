package demo.prototype.controller;

import demo.prototype.dto.DetailsDto;
import demo.prototype.entity.Availability;
import demo.prototype.entity.Details;
import demo.prototype.services.AppHandlingServices;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RestController
@RequestMapping("/apps")
public class ApplicationController {

    private AppHandlingServices appHServices;

    public ApplicationController(AppHandlingServices appHServices) {
        this.appHServices = appHServices;
    }

    @Operation(
            summary = "Find application details by title.",
            description = "Send the title of the application you want to get the details from."
    )
    @GetMapping("/find/name/{title}")
    ResponseEntity<?> findAppDetails(
            @PathVariable
            String title){

        List<Details> detailsList = this.appHServices.getDetailsByTitle(title);
        return ResponseEntity.ok(detailsList);
    }

    @Operation(
            summary = "Find application availability by title.",
            description = "Send the title of the application you want to get the availability status from."
    )
    @GetMapping("/find/name/{title}/availability")
    ResponseEntity<?> findAppAvailability(
            @PathVariable
            String title){

        List<Details> detailsList = this.appHServices.getDetailsByTitle(title);
        Availability body = this.appHServices.getAvailabilityById(detailsList.getLast().getId());
        return ResponseEntity.ok(body);
    }

    @Operation(
            summary = "Find application details by id.",
            description = "Send the id of the application you want to get the details from."
    )
    @GetMapping("/find/{id}")
    ResponseEntity<?> findAppDetailsById(
            @PathVariable
            Long id){

        Details detailsList = this.appHServices.getDetailsById(id);
        return ResponseEntity.ok(detailsList);
    }

    @Operation(
            summary = "Find application availability by id.",
            description = "Send the id of the application you want to get the availability status from."
    )
    @GetMapping("/find/{id}/availability")
    ResponseEntity<?> findAppAvailabilityById(
            @PathVariable
            Long id){

        Availability body = this.appHServices.getAvailabilityById(id);
        return ResponseEntity.ok(body);
    }

    @Operation(
            summary = "Save the information of an application.",
            description = "Save the details of applications in the database."
    )
    @PostMapping("/add/details")
    ResponseEntity addAppInformation(@Valid @RequestBody DetailsDto detailsObject){
        this.appHServices.addAppDetails(detailsObject);
        return ResponseEntity.noContent().build();
    }
}
