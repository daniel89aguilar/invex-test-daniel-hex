package com.invex.employees.infrastructure.adapter.in.rest.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Objeto de salida con los datos del empleado que se devuelve en las respuestas
 * API.
 */
@Data
@Schema(description = "Datos del empleado devueltos por el API")
public class EmployeeResponseDTO {

    @Schema(description = "ID único del empleado", example = "1")
    private Long id;

    @Schema(description = "Primer nombre", example = "Juan")
    private String firstName;

    @Schema(description = "Segundo nombre", example = "Carlos")
    private String middleName;

    @Schema(description = "Apellido paterno", example = "García")
    private String paternalSurname;

    @Schema(description = "Apellido materno", example = "López")
    private String maternalSurname;

    @Schema(description = "Edad en años", example = "35")
    private Integer age;

    @Schema(description = "Sexo: M o F", example = "M")
    private String gender;

    @JsonFormat(pattern = "dd-MM-yyyy")
    @Schema(description = "Fecha de nacimiento", example = "15-06-1989")
    private LocalDate birthDate;

    @Schema(description = "Puesto de trabajo", example = "Desarrollador Senior")
    private String position;

    @JsonFormat(pattern = "dd-MM-yyyy HH:mm:ss")
    @Schema(description = "Fecha de alta en el sistema")
    private LocalDateTime registrationDate;

    @Schema(description = "Indica si el empleado está activo", example = "true")
    private Boolean active;
}
