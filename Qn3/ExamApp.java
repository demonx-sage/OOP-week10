package Qn3;

public class ExamApp {
    public static void main(String[] args) {
        Student s1 = new ScienceStudent(123, "Henry", 40);
        Student s2 = new ManagementStudent(456, "Katy", 50);
        
        System.out.println("===Science===");
        System.out.println(s1);
        System.out.println("Result: " + s1.calculateResult());
        System.out.println("Result with Grace Marks: " + s1.calculateResult(5));

        System.out.println();
        
        System.out.println("===Management===");
        System.out.println(s2);
        System.out.println("Result: " + s2.calculateResult());
        System.out.println("Result with Grace Marks: " + s2.calculateResult(4));
    }
}