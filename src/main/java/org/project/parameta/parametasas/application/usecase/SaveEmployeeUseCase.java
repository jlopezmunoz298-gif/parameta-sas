package org.project.parameta.parametasas.application.usecase;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.project.parameta.parametasas.application.dtos.AgeEmployee;
import org.project.parameta.parametasas.application.dtos.DateVinculation;
import org.project.parameta.parametasas.application.dtos.EmployeeDTO;
import org.project.parameta.parametasas.application.dtos.EmployeeResponse;
import org.project.parameta.parametasas.domain.empleado.Employee;
import org.project.parameta.parametasas.domain.empleado.gateway.SoapServiceGateway;
import org.project.parameta.parametasas.domain.exception.NotIsAdultException;
import org.springframework.stereotype.Service;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
@Slf4j
@Service
@RequiredArgsConstructor
public class SaveEmployeeUseCase {

    private final SoapServiceGateway servicio;

    public EmployeeResponse saveEmployee(EmployeeDTO employee) throws ParseException {
        AgeEmployee ageEmployee = getAge(employee.fechaNacimiento());
        DateVinculation dateVinculation = getDateVinculation(employee.fechaVinculacionCompania());
        if (ageEmployee.getAnios()<18){
            throw new NotIsAdultException("El empleado no es mayor de edad");
        }
        Employee response = servicio.saveEmployee(buildEmployee(employee));
        log.info("Response: {}", response);
        return new EmployeeResponse(response, dateVinculation, ageEmployee);
    }

    private AgeEmployee getAge(String fechaNacimiento){
        LocalDate nacimiento = LocalDate.parse(fechaNacimiento,DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        Period period = Period.between(nacimiento, LocalDate.now());
        return new AgeEmployee(period.getYears(), period.getMonths(), period.getDays());
    }

    private DateVinculation getDateVinculation(String fechaVinculacionCompania){
        LocalDate vinculation = LocalDate.parse(fechaVinculacionCompania,DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        Period period = Period.between(vinculation, LocalDate.now());
        return new DateVinculation(period.getYears(), period.getMonths(), period.getDays());
    }

    private Employee buildEmployee(EmployeeDTO dto) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);
        Date fechaNacimiento = sdf.parse(dto.fechaNacimiento());
        Date fechaVinculacion = sdf.parse(dto.fechaVinculacionCompania());
        Employee employee = new Employee();
        employee.setNombres(dto.nombres());
        employee.setApellidos(dto.apellidos());
        employee.setTipoDocumento(dto.tipoDocumento());
        employee.setNumeroDocumento(dto.numeroDocumento());
        employee.setFechaNacimiento(fechaNacimiento);
        employee.setFechaVinculacionCompania(fechaVinculacion);
        employee.setCargo(dto.cargo());
        employee.setSalario(dto.salario());
        return employee;
    }

}
