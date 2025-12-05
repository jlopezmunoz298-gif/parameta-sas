package org.project.parameta.parametasas.infrastructure.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.project.parameta.parametasas.application.dtos.EmployeeDTO;
import org.project.parameta.parametasas.application.dtos.EmployeeResponse;
import org.project.parameta.parametasas.application.usecase.SaveEmployeeUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.ParseException;

@RestController
@RequestMapping("/api/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final SaveEmployeeUseCase useCase;

    @GetMapping
    public ResponseEntity<EmployeeResponse> getEmployee(@Valid EmployeeDTO  employeeDTO) throws ParseException {
        return ResponseEntity.ok(useCase.saveEmployee(employeeDTO));
    }

}
