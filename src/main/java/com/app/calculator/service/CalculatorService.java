package com.app.calculator.service;

import com.app.calculator.dto.CalculationResponse;
import com.app.calculator.model.Calculation;
import com.app.calculator.model.Operation;
import com.app.calculator.repository.CalculationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CalculatorService {

    private final CalculationRepository calculationRepository;

    public CalculationResponse calculate(long number1, long number2, Operation operation) {

        log.info("Calculating {} {} {}", number1, operation, number2);

        Calculation calc = new Calculation();
        calc.setNumber1(number1);
        calc.setNumber2(number2);
        calc.setOperation(operation);
        calc.setResult(operation.apply(number1, number2));

        Calculation savedCalc = calculationRepository.save(calc);

        return mapToResponse(savedCalc);
    }

    public List<CalculationResponse> getHistory() {
        return calculationRepository.findAll()
                .stream()
                .map(calculation -> mapToResponse(calculation))
                .toList();
    }

    public CalculationResponse mapToResponse(Calculation calculation) {
        CalculationResponse response = new CalculationResponse();
        response.setNumber1(calculation.getNumber1());
        response.setNumber2(calculation.getNumber2());
        response.setOperation(calculation.getOperation());
        response.setResult(calculation.getResult());
        response.setCreationDate(calculation.getCreationDate());
        return response;
    }
}
