package org.project.parameta.parametasas.domain.empleado;

import lombok.Data;

import java.util.Date;

@Data
public class Employee {

    Long id;
    String nombres;
    String apellidos;
    String tipoDocumento;
    String numeroDocumento;
    Date fechaNacimiento;
    Date fechaVinculacionCompania;
    String cargo;
    Double salario;

}
