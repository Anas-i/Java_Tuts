public class Student {
    String studentName;
    int age;

    /*Student(String studentName , int age){
        this.studentName = studentName;
        this.age = age;
    }*/

    @Override
    public String toString(){
        return "Student{" + "Student Name= " + studentName + ", Age= " + age + "}";
    }


    public static void main(String[] args) {
        Student newStudent = new Student();
        newStudent.studentName = "Ramesh";
        newStudent.age = 15;
        System.out.println(newStudent);
    }
}

