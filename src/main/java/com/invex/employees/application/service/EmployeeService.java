package com.invex.employees.application.service;

import com.invex.employees.application.port.in.EmployeeUseCase;
import com.invex.employees.application.port.out.EmployeeRepositoryPort;
import com.invex.employees.domain.model.Employee;
import com.invex.employees.infrastructure.exception.EmployeeNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeService implements EmployeeUseCase {

    private final EmployeeRepositoryPort repository;

    @Override
    public List<Employee> findAll() {
        log.info("Fetching all employees");
        return repository.findAll();
    }

    @Override
    public Employee findById(Long id) {
        log.info("Fetching employee with id: {}", id);
        return repository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
    }

    @Override
    public List<Employee> saveAll(List<Employee> employees) {
        log.info("Saving {} employee(s)", employees.size());
        List<Employee> withTimestamp = employees.stream()
                .map(e -> {
                    e.setRegistrationDate(LocalDateTime.now());
                    e.setActive(Boolean.TRUE);
                    return e;
                })
                .collect(Collectors.toList());
        return repository.saveAll(withTimestamp);
    }

    @Override
    public Employee update(Long id, Employee incoming) {
        log.info("Updating employee with id: {}", id);
        Employee existing = findById(id);

        if (incoming.getFirstName() != null)
            existing.setFirstName(incoming.getFirstName());
        if (incoming.getMiddleName() != null)
            existing.setMiddleName(incoming.getMiddleName());
        if (incoming.getPaternalSurname() != null)
            existing.setPaternalSurname(incoming.getPaternalSurname());
        if (incoming.getMaternalSurname() != null)
            existing.setMaternalSurname(incoming.getMaternalSurname());
        if (incoming.getAge() != null)
            existing.setAge(incoming.getAge());
        if (incoming.getGender() != null)
            existing.setGender(incoming.getGender());
        if (incoming.getBirthDate() != null)
            existing.setBirthDate(incoming.getBirthDate());
        if (incoming.getPosition() != null)
            existing.setPosition(incoming.getPosition());
        if (incoming.getActive() != null)
            existing.setActive(incoming.getActive());

        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        log.info("Deleting employee with id: {}", id);
        findById(id);
        repository.deleteById(id);
    }

    @Override
    public List<Employee> searchByName(String name) {
        log.info("Searching employees by name: {}", name);
        return repository.findByFirstNameContaining(name);
    }
}
