package org.project.parameta.parametasas.application.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record EmployeeDTO(
        @Valid
        @NotNull(message = "El campo nombres no puede estar nulo")
        @NotEmpty(message = "El campo nombres no puede estar vacio")
        String nombres,
        @Valid
        @NotNull(message = "El campo apellidos no puede estar nulo")
        @NotEmpty(message = "El campo apellidos no puede estar vacio")
        String apellidos,
        @Valid
        @NotNull(message = "El campo tipo de documento no puede estar nulo")
        @NotEmpty(message = "El campo tipo de documento no puede estar vacio")
        String tipoDocumento,
        @Valid
        @NotNull(message = "El campo numero de documento no puede estar nulo")
        @NotEmpty(message = "El campo numero de documento no puede estar vacio")
        String numeroDocumento,
        @Valid
        @NotNull
        @Pattern(
                regexp = "^\\d{4}-\\d{2}-\\d{2}$",
                message = "La fecha debe tener el formato yyyy-MM-dd"
        )
        String fechaNacimiento,
        @Valid
        @NotNull
        @Pattern(
                regexp = "^\\d{4}-\\d{2}-\\d{2}$",
                message = "La fecha debe tener el formato yyyy-MM-dd"
        )
        String fechaVinculacionCompania,
        @Valid
        @NotNull(message = "El campo cargo no puede estar nulo")
        @NotEmpty(message = "El campo cargo no puede estar vacio")
        String cargo,
        @Valid
        @Min(value = 0)
        Double salario
) {
}
