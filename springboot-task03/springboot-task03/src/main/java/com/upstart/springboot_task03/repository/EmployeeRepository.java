package com.upstart.springboot_task03.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.upstart.springboot_task03.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}
