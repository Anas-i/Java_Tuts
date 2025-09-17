package com.anas.oops;

public class Employee {

    private String name;
    private int id;
    private int salary;

    // Constructor
    public Employee(String name, int id, int salary) {
        this.name = name;
        this.id = id;
        setSalary(salary); // using setter to validate
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Getter and Setter for Salary with validation
    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        if (salary >= 0){
            this.salary = salary;
        }
        else {
            System.out.println("Invalid salary! Setting salary to 0.");
            this.salary = 0;
        }
    }

    // Display Employee Details
    public void displayInfo() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("------------------------");
    }


    public static void main(String[] args) {
        Employee e1 = new Employee("Amit", 101, 50000);
        Employee e2 = new Employee("Sara", 102, -1000); // invalid salary displayed at the time of object creation itself
        Employee e3 = new Employee("John", 103, 60000);


        e1.displayInfo();
        e2.displayInfo();
        e3.displayInfo();
    }
}
