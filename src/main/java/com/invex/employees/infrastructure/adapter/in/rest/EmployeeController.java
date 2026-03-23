package com.invex.employees.infrastructure.adapter.in.rest;

import com.invex.employees.application.port.in.EmployeeUseCase;
import com.invex.employees.domain.model.Employee;
import com.invex.employees.infrastructure.adapter.in.rest.dto.EmployeeRequestDTO;
import com.invex.employees.infrastructure.adapter.in.rest.dto.EmployeeResponseDTO;
import com.invex.employees.infrastructure.mapper.EmployeeMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * Controlador REST que expone los endpoints del recurso /employees.
 */
@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
@Tag(name = "Employees", description = "Operaciones sobre empleados")
public class EmployeeController {

    private final EmployeeUseCase useCase;
    private final EmployeeMapper mapper;

    @GetMapping
    @Operation(summary = "Obtener todos los empleados")
    public ResponseEntity<List<EmployeeResponseDTO>> getAll() {
        List<Employee> employees = useCase.findAll();
        return ResponseEntity.ok(mapper.toResponseList(employees));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un empleado por ID")
    public ResponseEntity<EmployeeResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.toResponse(useCase.findById(id)));
    }

    @PostMapping
    @Operation(summary = "Crear uno o varios empleados")
    public ResponseEntity<List<EmployeeResponseDTO>> create(
            @Valid @RequestBody List<EmployeeRequestDTO> requests) {
        List<Employee> saved = useCase.saveAll(mapper.toDomainList(requests));
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponseList(saved));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un empleado")
    public ResponseEntity<EmployeeResponseDTO> update(
            @PathVariable Long id,
            @RequestBody EmployeeRequestDTO request) {
        Employee updated = useCase.update(id, mapper.toDomain(request));
        return ResponseEntity.ok(mapper.toResponse(updated));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un empleado")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        useCase.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    @Operation(summary = "Buscar empleados por nombre")
    public ResponseEntity<List<EmployeeResponseDTO>> search(@RequestParam String name) {
        List<Employee> results = useCase.searchByName(name);
        return ResponseEntity.ok(mapper.toResponseList(results));
    }
}
