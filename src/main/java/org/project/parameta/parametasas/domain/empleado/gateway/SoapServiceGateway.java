package org.project.parameta.parametasas.domain.empleado.gateway;

import org.project.parameta.parametasas.domain.empleado.Employee;

public interface SoapServiceGateway {
    Employee saveEmployee(Employee employee);
}
