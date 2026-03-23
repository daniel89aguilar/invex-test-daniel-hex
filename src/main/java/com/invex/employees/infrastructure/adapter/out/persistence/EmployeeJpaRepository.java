package com.invex.employees.infrastructure.adapter.out.persistence;

import com.invex.employees.infrastructure.adapter.out.persistence.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeJpaRepository extends JpaRepository<EmployeeEntity, Long> {

    List<EmployeeEntity> findByFirstNameContainingIgnoreCase(String firstName);
}
