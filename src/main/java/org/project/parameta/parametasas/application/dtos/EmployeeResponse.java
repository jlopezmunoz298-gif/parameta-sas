package org.project.parameta.parametasas.application.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.project.parameta.parametasas.domain.empleado.Employee;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeResponse {
    private Employee empleado;
    private DateVinculation tiempoVinculacion;
    private AgeEmployee edad;

}
