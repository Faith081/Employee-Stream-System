package services;

import models.Employee;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class EmployeeService {

    public void displayEmployee( List<Employee> employees){
        Consumer<Employee> employeeConsumer =
                employee -> System.out.println(employee);

        employees.forEach(employeeConsumer);
    }


  public List<String> displayItEmployees(List<Employee> employees){
       return  employees.stream()
               .filter(employee -> employee.getDepartment().equals("IT"))
               .map(Employee::getName)
               .toList();
  };



    public List<String> displayEmployeeNames(List<Employee> employees ){



       return employees.stream()
                .map(Employee :: getName)
               .toList();
    }



    // this map= this is getting the total sumof the salary
    public Double sumTotalSalary(List<Employee> employees){

        return employees.stream()
                .mapToDouble(Employee::getSalary)
                .sum();

    }


    // this is sorting
    public List<Employee> sortEmployeeBySalary(List<Employee> employees){
        return employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .toList();
    }


    public Double employeeHightesSalary(List<Employee> employees){

        return employees.stream()
                .map(Employee::getSalary)
                .reduce(0.0, (highestSalary, salary) -> Math.max(highestSalary, salary));

    }



          // grouping by department
    public Map<String, List<Employee>> groupEmployeesByDepartment(List<Employee> employees){
        return employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));


    }





}
