package com.app.calculator.dto;

import com.app.calculator.model.Operation;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CalculationResponse {

    private long number1;
    private long number2;
    private Operation operation;
    private double result;
    private LocalDateTime creationDate;
}
