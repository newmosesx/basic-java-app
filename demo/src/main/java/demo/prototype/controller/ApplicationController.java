package demo.prototype.controller;

import demo.prototype.dto.DetailsDto;
import demo.prototype.entity.Availability;
import demo.prototype.entity.Details;
import demo.prototype.services.AppHandlingServices;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/app/handling")
public class ApplicationController {

    AppHandlingServices appHServices;

    @Operation(
            summary = "Find app details.",
            description = "Send the title to get the app details."
    )
    @GetMapping("/finding/details")
    ResponseEntity<List<Details>> findAppDetails(String title){
        return ResponseEntity.ok(this.appHServices.getDetailsByTitle(title));
    }

    @Operation(
            summary = "Find app availability.",
            description = "Send the title to get the app availability."
    )
    @GetMapping("/finding/availability")
    ResponseEntity<List<Availability>> findAppAvailability(String title){
        return ResponseEntity.ok(this.appHServices.getAvailabilityByTitle(title));
    }

    @Operation(
            summary = "Add the app's details.",
            description = "Save the details of applications in the database."
    )
    @PostMapping("/add/details")
    ResponseEntity addAppDetails(DetailsDto detailsObject){
        this.appHServices.addAppDetails(detailsObject);
        return ResponseEntity.noContent().build();
    }
}
