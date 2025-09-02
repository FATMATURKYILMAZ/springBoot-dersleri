package com.fatmaturkyilmaz.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fatmaturkyilmaz.Entity.Employee;

public interface EmpRepo extends JpaRepository<Employee, Integer> {

}
