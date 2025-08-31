package com.springboot.app.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.springboot.app.model.Employee;
import com.springboot.app.repository.EmployeeRepository;
import com.springboot.app.service.EmployeeService;
import com.springboot.app.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
  
  private final EmployeeRepository employeeRepository;

  @Override
  public Employee saveEmployee(Employee employee) {
    return employeeRepository.save(employee);
  }

  @Override
  public List<Employee> getAllEmployees() {
    return employeeRepository.findAll();
  }

  @Override
  public Employee getEmployeeById(long id) {
    return employeeRepository.findById(id).orElseThrow(
      () -> new ResourceNotFoundException("Employee", "Id", id)
    );
  }

  @Override
  public Employee updateEmployee(Employee employee, long id) {
    // Check if employee with given id exists in the DB
    Employee existingEmployee = employeeRepository.findById(id).orElseThrow(
      () -> new ResourceNotFoundException("Employee", "Id", id)
    );

    existingEmployee.setFirstName(employee.getFirstName());
    existingEmployee.setLastName(employee.getLastName());
    existingEmployee.setEmail(employee.getEmail());
    employeeRepository.save(existingEmployee);
    return existingEmployee;
  }

  @Override
  public void deleteEmployee(long id) {
    employeeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee", "Id", id));
    employeeRepository.deleteById(id);
  }
}
