package com.example.calculator.service;

import com.example.calculator.model.Operation;
import com.example.calculator.repository.CalculatorRepository;
import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    private final CalculatorRepository calculatorRepository;

    public CalculatorService(CalculatorRepository calculatorRepository) {
        this.calculatorRepository = calculatorRepository;
    }

    public double add(double a, double b) {
        double result = a + b;
        calculatorRepository.save(new Operation("ADD", a, b, result));
        return result;
    }

    public double subtract(double a, double b) {
        double result = a - b;
        calculatorRepository.save(new Operation("SUBTRACT", a, b, result));
        return result;
    }

    public double multiply(double a, double b) {
        double result = a * b;
        calculatorRepository.save(new Operation("MULTIPLY", a, b, result));
        return result;
    }

    public double divide(double a, double b) {
        if (b == 0) throw new ArithmeticException("Cannot divide by zero");
        double result = a / b;
        calculatorRepository.save(new Operation("DIVIDE", a, b, result));
        return result;
    }
}
