package app;


import models.Employee;
import services.EmployeeService;
import utils.EmployeeData;

import java.util.List;
import java.util.Map;

public class main {

    public static void main(String[] args){

        EmployeeData employeeData = new EmployeeData();

        EmployeeService employeeService = new EmployeeService();

        List<Employee> employees = employeeData.getEmployees();

        List<String> employ = employeeService.displayEmployeeNames(employees);
        List<String> employees1 = employeeService.displayItEmployees(employees);
        Map<String, List<Employee>> department = employeeService.groupEmployeesByDepartment(employees);

        Double employ3 = employeeService.employeeHightesSalary(employees);


        Double employ4 = employeeService.sumTotalSalary(employees);

        List<Employee> employ5 = employeeService.sortEmployeeBySalary(employees);

        employeeService.displayEmployee(employees);


        // method referencing
        employees.forEach(System.out::println);

//        we can use lambda method
        employees.forEach(employee -> System.out.println(employee));
        employ.forEach(System.out::println);

        employees1.forEach(System.out::println);

        department.forEach((department1, epmloyeesList) ->{

            System.out.println(department);

            epmloyeesList.forEach(System.out::println);

        });

        System.out.println(employ3);
        System.out.println(employ4);


        employ5.forEach(System.out::println);



    }




}
