package org.project.parameta.parametasas.infrastructure.repository;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "employee")
@Entity
public class EmployeeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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
