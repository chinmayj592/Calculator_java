package com.example.calculator.repository;

import com.example.calculator.model.Operation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CalculatorRepository extends JpaRepository<Operation, Long> {
}
