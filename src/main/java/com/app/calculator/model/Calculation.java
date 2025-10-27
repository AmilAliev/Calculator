package com.app.calculator.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Data
public class Calculation {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private long number1;
    private long number2;

    @Enumerated(EnumType.STRING)
    private Operation operation;
    private double result;

    @CreationTimestamp
    private LocalDateTime creationDate;

}
