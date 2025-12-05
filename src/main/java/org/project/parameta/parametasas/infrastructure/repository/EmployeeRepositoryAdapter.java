package org.project.parameta.parametasas.infrastructure.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.project.parameta.parametasas.domain.empleado.Employee;
import org.project.parameta.parametasas.domain.empleado.gateway.EmployeeRepositoryGateway;
import org.project.parameta.parametasas.infrastructure.repository.helpers.JpaAdapterOperations;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepositoryAdapter extends JpaAdapterOperations<Employee, EmployeeEntity, Long, EmployeeRepository>
        implements EmployeeRepositoryGateway {

    public EmployeeRepositoryAdapter(EmployeeRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.convertValue(d, Employee.class));
    }

}
