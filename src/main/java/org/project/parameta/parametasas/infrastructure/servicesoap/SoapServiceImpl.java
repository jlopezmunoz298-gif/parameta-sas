package org.project.parameta.parametasas.infrastructure.servicesoap;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import lombok.RequiredArgsConstructor;
import org.project.parameta.parametasas.domain.empleado.Employee;
import org.project.parameta.parametasas.domain.empleado.gateway.EmployeeRepositoryGateway;
import org.project.parameta.parametasas.domain.empleado.gateway.SoapServiceGateway;
import org.springframework.stereotype.Service;
@Service
@RequiredArgsConstructor
@WebService
public class SoapServiceImpl implements SoapServiceGateway {

    private final EmployeeRepositoryGateway repository;

    @WebMethod
    @Override
    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }
}
