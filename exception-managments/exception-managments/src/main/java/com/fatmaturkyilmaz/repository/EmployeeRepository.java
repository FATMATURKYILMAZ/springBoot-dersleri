package com.fatmaturkyilmaz.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fatmaturkyilmaz.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{

}
