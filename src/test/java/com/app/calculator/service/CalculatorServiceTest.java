package com.app.calculator.service;

import com.app.calculator.dto.CalculationResponse;
import com.app.calculator.model.Calculation;
import com.app.calculator.model.Operation;
import com.app.calculator.repository.CalculationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for CalculatorService.
 */
@ExtendWith(MockitoExtension.class)
class CalculatorServiceTest {

    @Mock
    private CalculationRepository calculationRepository;

    @InjectMocks
    private CalculatorService calculatorService;

    @Test
    void testCalculate_addition_savesAndReturnsResponse() {
        long a = 5;
        long b = 3;
        Operation op = Operation.ADD;

        when(calculationRepository.save(any(Calculation.class))).thenAnswer(invocation -> {
            Calculation c = invocation.getArgument(0);
            c.setId(1L);
            c.setCreationDate(LocalDateTime.of(2025, 11, 7, 0, 0));
            return c;
        });

        CalculationResponse response = calculatorService.calculate(a, b, op);

        assertNotNull(response);
        assertEquals(a, response.getNumber1());
        assertEquals(b, response.getNumber2());
        assertEquals(op, response.getOperation());
        assertEquals(8.0, response.getResult());
        assertNotNull(response.getCreationDate());

        ArgumentCaptor<Calculation> captor = ArgumentCaptor.forClass(Calculation.class);
        verify(calculationRepository, times(1)).save(captor.capture());
        Calculation saved = captor.getValue();
        assertEquals(a, saved.getNumber1());
        assertEquals(b, saved.getNumber2());
        assertEquals(op, saved.getOperation());
        assertEquals(8.0, saved.getResult());
    }

    @Test
    void testGetHistory_returnsMappedResponses() {
        Calculation c1 = new Calculation();
        c1.setId(1L);
        c1.setNumber1(2);
        c1.setNumber2(3);
        c1.setOperation(Operation.MULTIPLY);
        c1.setResult(6.0);
        c1.setCreationDate(LocalDateTime.of(2025, 11, 7, 1, 0));

        Calculation c2 = new Calculation();
        c2.setId(2L);
        c2.setNumber1(10);
        c2.setNumber2(2);
        c2.setOperation(Operation.DIVIDE);
        c2.setResult(5.0);
        c2.setCreationDate(LocalDateTime.of(2025, 11, 7, 2, 0));

        when(calculationRepository.findAll()).thenReturn(List.of(c1, c2));

        List<CalculationResponse> history = calculatorService.getHistory();

        assertNotNull(history);
        assertEquals(2, history.size());

        CalculationResponse r1 = history.get(0);
        assertEquals(2, r1.getNumber1());
        assertEquals(3, r1.getNumber2());
        assertEquals(Operation.MULTIPLY, r1.getOperation());
        assertEquals(6.0, r1.getResult());
        assertNotNull(r1.getCreationDate());

        CalculationResponse r2 = history.get(1);
        assertEquals(10, r2.getNumber1());
        assertEquals(2, r2.getNumber2());
        assertEquals(Operation.DIVIDE, r2.getOperation());
        assertEquals(5.0, r2.getResult());
        assertNotNull(r2.getCreationDate());

        verify(calculationRepository, times(1)).findAll();
    }

    @Test
    void testCalculate_divideByZero_throwsAndDoesNotSave() {
        long a = 10;
        long b = 0;
        Operation op = Operation.DIVIDE;

        assertThrows(IllegalArgumentException.class, () -> calculatorService.calculate(a, b, op));
        verify(calculationRepository, never()).save(any());
    }
}
