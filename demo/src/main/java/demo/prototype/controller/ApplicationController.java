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
@RequestMapping("/app/handling")
public class ApplicationController {

    AppHandlingServices appHServices;

    public ApplicationController(AppHandlingServices appHServices) {
        this.appHServices = appHServices;
    }

    @Operation(
            summary = "Find the app's info.",
            description = "Send the title to get the app details."
    )
    @GetMapping("/finding/details/{mode}/{item}")
    ResponseEntity<?> findAppInformation(
            @PathVariable
            String mode,
            @PathVariable
            String item){

        List<Details> detailsList = this.appHServices.getDetailsByTitle(item);
        if (mode.equalsIgnoreCase("availability")){
            Availability body = this.appHServices.getAvailabilityById(detailsList.getLast().getId());
            return ResponseEntity.ok(body);
        } else{
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(
            summary = "Add the app's info.",
            description = "Save the details of applications in the database."
    )
    @PostMapping("/add/details")
    ResponseEntity addAppInformation(@Valid @RequestBody DetailsDto detailsObject){
        this.appHServices.addAppDetails(detailsObject);
        return ResponseEntity.noContent().build();
    }
}
