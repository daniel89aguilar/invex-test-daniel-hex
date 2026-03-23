package com.invex.employees.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    private Long id;
    private String firstName;
    private String middleName;
    private String paternalSurname;
    private String maternalSurname;
    private Integer age;

    /** Valores válidos: M o F */
    private String gender;

    /** Formato dd-MM-yyyy */
    private LocalDate birthDate;

    private String position;

    /** Se asigna automáticamente al crear el empleado */
    private LocalDateTime registrationDate;

    /** true = activo, false = dado de baja */
    private Boolean active;
}
