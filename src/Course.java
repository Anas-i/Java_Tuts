class Course {
    static int maxCapacity = 50;
    String courseName;
    int enrollments;
    String [] enrolledStudents;

    Course(String courseName){
        this.courseName = courseName;
        this.enrollments = 0;
        this.enrolledStudents = new String[maxCapacity];
    }

    static void setMaxCapacity(int maxCapacity){
        Course.maxCapacity = maxCapacity;
    }

    void enrollStudent(String studentName){
        enrolledStudents[enrollments] = studentName;
        enrollments++;
    }

    void unenrollStudent(String studentName){
        System.out.println("Student removed from the course");
        enrollments--;
    }

    public static void main(String[] args) {
        Course java = new Course("Java for Beginners");
        System.out.println(java.courseName);
        System.out.println(java.enrollments);
        setMaxCapacity(5);
        System.out.println(maxCapacity);
        java.enrollStudent("Yash");
        java.enrollStudent("Ritik");
        java.enrollStudent("Rohan");
        java.unenrollStudent("Ritik");
        java.enrollStudent("Some");

        for (String student : java.enrolledStudents){
            System.out.print(student);
        }
    }
}
