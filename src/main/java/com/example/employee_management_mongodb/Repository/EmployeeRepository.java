package com.example.employee_management_mongodb.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.employee_management_mongodb.Model.Employee;

public interface EmployeeRepository extends MongoRepository<Employee, String> {
}
