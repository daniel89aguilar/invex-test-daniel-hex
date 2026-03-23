package com.invex.employees.application.service;

import com.invex.employees.application.port.out.EmployeeRepositoryPort;
import com.invex.employees.domain.model.Employee;
import com.invex.employees.infrastructure.exception.EmployeeNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepositoryPort repository;

    @InjectMocks
    private EmployeeService service;

    private Employee sampleEmployee;

    @BeforeEach
    void setUp() {
        sampleEmployee = Employee.builder()
                .id(1L)
                .firstName("Juan")
                .paternalSurname("García")
                .age(30)
                .active(true)
                .build();
    }

    @Test
    @DisplayName("findAll - debe devolver todos los empleados del repositorio")
    void findAll_returnsAllEmployees() {
        when(repository.findAll()).thenReturn(List.of(sampleEmployee));

        List<Employee> result = service.findAll();

        assertEquals(1, result.size());
        verify(repository, times(1)).findAll();
    }

    @Test
    @DisplayName("findById - debe devolver el empleado cuando el ID existe")
    void findById_returnsEmployee_whenExists() {
        when(repository.findById(1L)).thenReturn(Optional.of(sampleEmployee));

        Employee result = service.findById(1L);

        assertNotNull(result);
        assertEquals("Juan", result.getFirstName());
    }

    @Test
    @DisplayName("findById - debe lanzar excepción cuando el ID no existe")
    void findById_throwsException_whenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EmployeeNotFoundException.class, () -> service.findById(99L));
    }

    @Test
    @DisplayName("saveAll - debe asignar fecha de alta automáticamente antes de guardar")
    void saveAll_setsRegistrationDate() {
        Employee input = Employee.builder().firstName("Ana").paternalSurname("López").age(25).build();
        when(repository.saveAll(anyList())).thenAnswer(inv -> inv.getArgument(0));

        List<Employee> saved = service.saveAll(List.of(input));

        assertNotNull(saved.get(0).getRegistrationDate());
        assertTrue(saved.get(0).getActive());
    }

    @Test
    @DisplayName("delete - debe lanzar excepción cuando se intenta eliminar un ID inexistente")
    void delete_throwsException_whenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EmployeeNotFoundException.class, () -> service.delete(99L));
    }
}
