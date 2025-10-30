package com.t2404e.thispringboot.service;

import com.t2404e.thispringboot.entity.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {

    List<Employee> getAll(String keyword);

    Employee save(Employee employee);

    Optional<Employee> findById(Long id);

    void deleteById(Long id);
}
