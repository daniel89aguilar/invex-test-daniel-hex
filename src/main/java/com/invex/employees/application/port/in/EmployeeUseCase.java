package com.invex.employees.application.port.in;

import com.invex.employees.domain.model.Employee;

import java.util.List;

public interface EmployeeUseCase {

    List<Employee> findAll();

    Employee findById(Long id);

    List<Employee> saveAll(List<Employee> employees);

    Employee update(Long id, Employee employee);

    void delete(Long id);

    List<Employee> searchByName(String name);
}
