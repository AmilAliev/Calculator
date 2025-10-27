    package com.app.calculator.dto;

    import com.app.calculator.model.Operation;
    import jakarta.validation.constraints.NotNull;
    import lombok.Data;

    @Data
    public class CalculationRequest {

        private long number1;
        private long number2;
        @NotNull(message = "Operation must be provided")
        private Operation operation;
    }
