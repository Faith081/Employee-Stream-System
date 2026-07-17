package utils;

import models.Employee;

import java.util.ArrayList;
import java.util.List;

public class EmployeeData {

    public List<Employee> getEmployees(){

        List<Employee> employees = new ArrayList<>();


        employees.add(new Employee(
                "EMP001",
                "Joan Faith",
                "Finance",
                5,
                    200000.0    ,
                27

        ));


        employees.add(new Employee(
                "EMP002",
                "Kate Paul",
                "Accountant",
                4,
                150000.0,
                25

        ));



        employees.add(new Employee(
                "EMP002",
                "Kate Paul",
                "IT",
                4,
                150000.0,
                25

        ));


        employees.add(new Employee(
                "EMP003",
                "Agness Ben",
                "Banker",
                3,
                100000.0,
                26

        ));


        employees.add(new Employee(
                "EMP004",
                "Barry Paul",
                "Hr",
                4,
                150000.0,
                29

        ));

 return employees;

    }




}
