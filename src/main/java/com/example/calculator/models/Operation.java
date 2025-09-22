package com.example.calculator.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Operation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type; // ADD, SUBTRACT, MULTIPLY, DIVIDE
    private double number1;
    private double number2;
    private double result;

    public Operation() {}

    public Operation(String type, double number1, double number2, double result) {
        this.type = type;
        this.number1 = number1;
        this.number2 = number2;
        this.result = result;
    }


}
