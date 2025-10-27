package com.app.calculator.Controller;

import com.app.calculator.dto.CalculationRequest;
import com.app.calculator.dto.CalculationResponse;
import com.app.calculator.service.CalculatorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/calculator")
@RequiredArgsConstructor
public class CalculatorController {

    private final CalculatorService calculatorService;

    @PostMapping("/calculate")
    public ResponseEntity<CalculationResponse> calculate(@Valid @RequestBody CalculationRequest request) {
        CalculationResponse response = calculatorService.calculate(
                request.getNumber1(),
                request.getNumber2(),
                request.getOperation()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/history")
    public ResponseEntity<List<CalculationResponse>> getHistory() {
        return ResponseEntity.ok(calculatorService.getHistory());
    }
}
