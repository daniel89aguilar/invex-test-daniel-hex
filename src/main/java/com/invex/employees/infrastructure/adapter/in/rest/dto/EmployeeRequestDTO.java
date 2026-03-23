package com.invex.employees.infrastructure.adapter.in.rest.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.*;
import java.time.LocalDate;

/**
 * Objeto de entrada para crear o actualizar un empleado vía API.
 */
@Data
@Schema(description = "Datos del empleado para creación o actualización")
public class EmployeeRequestDTO {

    @NotBlank(message = "First name is required")
    @Size(max = 100)
    @Schema(description = "Primer nombre", example = "Juan")
    private String firstName;

    @Size(max = 100)
    @Schema(description = "Segundo nombre", example = "Carlos")
    private String middleName;

    @NotBlank(message = "Paternal surname is required")
    @Size(max = 100)
    @Schema(description = "Apellido paterno", example = "García")
    private String paternalSurname;

    @Size(max = 100)
    @Schema(description = "Apellido materno", example = "López")
    private String maternalSurname;

    @Min(value = 18, message = "Age must be at least 18")
    @Max(value = 100, message = "Age must be less than 100")
    @Schema(description = "Edad en años", example = "35")
    private Integer age;

    @Pattern(regexp = "^[MF]$", message = "Gender must be M or F")
    @Schema(description = "Sexo: M o F", example = "M")
    private String gender;

    @JsonFormat(pattern = "dd-MM-yyyy")
    @Schema(description = "Fecha de nacimiento (dd-MM-yyyy)", example = "15-06-1989")
    private LocalDate birthDate;

    @Size(max = 150)
    @Schema(description = "Puesto de trabajo", example = "Desarrollador Senior")
    private String position;

    @Schema(description = "Estado activo/inactivo", example = "true")
    private Boolean active;
}
