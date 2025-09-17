package com.anas.Employee;

class Employee {
    private String name;
    private int age;
    private double salary;

    Employee(String name, int age, double salary){
        this.name = name;
        this.age = age;
        this.salary =salary;
    }

    void displayEmployeeDetails(){
        System.out.printf("Employee details: {Name: %s , Age: %d , Salary: %.2f", name, age, salary);
    }

    public String getName(){
        return name;
    }

    public void setName(){
         this.name = name;
    }

    public int getAge(){
        return age;
    }

    public void setName(int age){
        this.age = age;
    }

    public double getSalary(){
        return salary;
    }

    public void setSalary(){
        this.salary = salary;
    }
}
