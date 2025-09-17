package com.anas.oops;

public class Student {

    private String name;

    private int rollNo;

    private char grade;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public char getGrade() {
        return grade;
    }

    public void setGrade(char grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "Student{" +
                "Name='" + name + '\'' +
                ", rollNo=" + rollNo +
                ", grade=" + grade +
                '}';
    }


    public static void main(String[] args) {
        Student stud1 = new Student();
        Student stud2 = new Student();

        stud1.setName("Akash");
        stud1.setRollNo(45322);
        stud1.setGrade('6');

        stud2.setName("Ajay");
        stud2.setRollNo(15622);
        stud2.setGrade('8');

        System.out.println("First student name: " + stud1.getName());
        System.out.println("First student roll no: " + stud1.getRollNo());
        System.out.println("First student grade: " + stud1.getGrade());
        System.out.println("Second student name: " + stud2.getName());
        System.out.println("Second student roll no: " + stud2.getRollNo());
        System.out.println("Second student grade: " + stud2.getGrade());
        System.out.println(stud1.toString());
        System.out.println(stud2.toString());

    }
}
