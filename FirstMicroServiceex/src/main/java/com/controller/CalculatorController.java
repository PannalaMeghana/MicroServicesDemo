package com.controller;

import com.CalculatorService;
import com.dto.CalculationRequest;
import com.dto.CalculationResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api")
public class CalculatorController {

    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @PostMapping("/calculate")
    public ResponseEntity<CalculationResponse> calculate(
            @RequestBody CalculationRequest request) {

        double result = calculatorService.calculate(
                request.getNum1(),
                request.getNum2(),
                request.getOperator()
        );

        return ResponseEntity.ok(new CalculationResponse(result));
    }
}

