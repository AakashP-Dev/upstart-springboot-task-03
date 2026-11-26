package com.upstart.springboot_task03.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.upstart.springboot_task03.dto.EmployeeRequestDto;
import com.upstart.springboot_task03.dto.EmployeeResponseDto;
import com.upstart.springboot_task03.entity.Department;
import com.upstart.springboot_task03.entity.Employee;
import com.upstart.springboot_task03.repository.DepartmentRepository;
import com.upstart.springboot_task03.repository.EmployeeRepository;

@Service
public class EmployeeService {
	private final EmployeeRepository employeeRepository;
	private final DepartmentRepository departmentRepository;
	
	public EmployeeService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
		this.employeeRepository = employeeRepository;
		this.departmentRepository = departmentRepository;
	}
	
	public EmployeeResponseDto saveEmployee(EmployeeRequestDto request) {
		String deptName = request.getDeptName().trim();
		
		Department dept = departmentRepository.findByDeptName(deptName);
		
		if(dept==null) {
			dept = new Department(deptName);
			dept = departmentRepository.save(dept);			
		}
		
		Employee emp = new Employee(request.getEmpName(), request.getRole(), dept);
		Employee savedEmp = employeeRepository.save(emp);
		
		
		return new EmployeeResponseDto(
				savedEmp.getEmpId(),
				savedEmp.getEmpName(),
				savedEmp.getRole(),
				dept.getDeptName());
	}
	
	public List<EmployeeResponseDto> getAllEmployees(){
		List<Employee> employees = employeeRepository.findAll();
		List<EmployeeResponseDto> responseList = new ArrayList<>();
		
		for(Employee emp: employees) {
			responseList.add(new EmployeeResponseDto(
					emp.getEmpId(), 
					emp.getEmpName(),
					emp.getRole(),
					emp.getDepartment().getDeptName()));
		}
		return responseList;
	}
}
