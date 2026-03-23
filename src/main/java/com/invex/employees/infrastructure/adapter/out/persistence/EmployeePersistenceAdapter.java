package com.invex.employees.infrastructure.adapter.out.persistence;

import com.invex.employees.application.port.out.EmployeeRepositoryPort;
import com.invex.employees.domain.model.Employee;
import com.invex.employees.infrastructure.adapter.out.persistence.entity.EmployeeEntity;
import com.invex.employees.infrastructure.mapper.EmployeeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class EmployeePersistenceAdapter implements EmployeeRepositoryPort {

    private final EmployeeJpaRepository jpaRepository;
    private final EmployeeMapper mapper;

    @Override
    public List<Employee> findAll() {
        return mapper.toDomainFromEntityList(jpaRepository.findAll());
    }

    @Override
    public Optional<Employee> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Employee> saveAll(List<Employee> employees) {
        List<EmployeeEntity> entities = employees.stream()
                .map(mapper::toEntity)
                .collect(Collectors.toList());
        return mapper.toDomainFromEntityList(jpaRepository.saveAll(entities));
    }

    @Override
    public Employee save(Employee employee) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(employee)));
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public List<Employee> findByFirstNameContaining(String name) {
        return mapper.toDomainFromEntityList(
                jpaRepository.findByFirstNameContainingIgnoreCase(name));
    }
}
