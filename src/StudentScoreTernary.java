public class StudentScoreTernary {
    public static void main(String[] args) {
        System.out.println("Welcome to student score");
        int marks = Utility.inputAnInteger("Please, enter your marks: ");

        String remarks = (marks > 80) ? "High" : ((marks >= 50) ? "Moderate" : "Low");
        System.out.println(remarks);
    }
}
