package com.controller;

import com.dto.InterestRequest;
import com.dto.InterestResponse;
import com.service.SimpleInterestService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping(
        value = "/api",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
)
public class SimpleInterestController {

    private final SimpleInterestService interestService;

    public SimpleInterestController(SimpleInterestService interestService) {
        this.interestService = interestService;
    }

    @PostMapping("/simple-interest")
    public ResponseEntity<InterestResponse> calculateInterest(
            @RequestBody InterestRequest request) {

        double interest = interestService.calculateInterest(
                request.getPrincipal(),
                request.getYears()
        );

        return ResponseEntity.ok(
                new InterestResponse(
                        request.getPrincipal(),
                        10,
                        request.getYears(),
                        interest
                )
        );
    }
}
