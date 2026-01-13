package Qn1;

public class HospitalApp{
    public static void main(String[] args) {
        
        Doctor doctor = new Doctor(100, "Hans", 20000, "Dermatologist", 1000);
        Nurse nurse = new Nurse(200, "Lisa", 15000, "Night", 10000);
        
        System.out.println("=== Doctor ===");
        System.out.println(doctor);
        System.out.println("Salary with 2 emergency cases: " + doctor.calculateSalary(2));
        System.out.println("=== Nurse ===");
        System.out.println(nurse);
    }
}