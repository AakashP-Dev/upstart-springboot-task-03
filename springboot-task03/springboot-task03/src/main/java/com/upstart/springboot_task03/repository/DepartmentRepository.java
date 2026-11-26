package com.upstart.springboot_task03.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.upstart.springboot_task03.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {
	Department findByDeptName(String deptName);
}