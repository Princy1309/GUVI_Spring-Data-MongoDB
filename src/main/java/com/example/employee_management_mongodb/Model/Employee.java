package com.example.employee_management_mongodb.Model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Document(collection = "employees")
@Data
public class Employee {

    @Id
    private String id; // MongoDB will generate ObjectId if not provided

    private String employeeId;
    private String employeeName;
    private String employeeEmail;
    private String location;

}
