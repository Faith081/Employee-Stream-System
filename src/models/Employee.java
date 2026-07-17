package models;

import java.math.BigDecimal;

public class Employee {
    private String id;
    private String name;
    private String department;
    private int yearsOfExperience;
    private Double salary;
    private int age;


    public Employee(String id, String name,
                    String department,
                    int yearsOfExperience,
                    Double salary,
                    int age){

        this.id = id;
        this.name = name;
        this.department = department;
        this.yearsOfExperience = yearsOfExperience;
        this.salary = salary;
        this.age = age;
    }



    public String getId(){
        return id;
    }


    public String getName(){
        return name;
    }

    public String getDepartment(){
        return  department;
    }


    public int getYearsOfExperience(){
        return yearsOfExperience;
    }


    public Double getSalary(){
        return salary;
    }


    public int getAge(){
        return age;
    }

    public void setId(String id){
        this.id = id;
    }


    public void setName(String name){
        this.name = name;
    }

    public void setDepartment(String department){
        this.department = department;
    }


    public void setSalary(Double salary){
        this.salary = salary;
    }

    public void setAge(int age){
        this.age = age;
    }


    public void setYearsOfExperience(int yearsOfExperience){
        this.yearsOfExperience = yearsOfExperience;
    }


    @Override
    public String toString() {
         return "Employee{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                ", age=" + age +
                ", yearsOfExperience=" + yearsOfExperience +
                '}';
    }
}
