package com.invex.employees.infrastructure.mapper;

import com.invex.employees.domain.model.Employee;
import com.invex.employees.infrastructure.adapter.in.rest.dto.EmployeeRequestDTO;
import com.invex.employees.infrastructure.adapter.in.rest.dto.EmployeeResponseDTO;
import com.invex.employees.infrastructure.adapter.out.persistence.entity.EmployeeEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;


@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    Employee toDomain(EmployeeRequestDTO dto);

    List<Employee> toDomainList(List<EmployeeRequestDTO> dtos);

    EmployeeResponseDTO toResponse(Employee employee);

    List<EmployeeResponseDTO> toResponseList(List<Employee> employees);

    Employee toDomain(EmployeeEntity entity);

    List<Employee> toDomainFromEntityList(List<EmployeeEntity> entities);

    @Mapping(target = "id", ignore = true)
    EmployeeEntity toEntity(Employee employee);
}
