package Qn1;

public class Doctor extends Person{
    private String specialization;
    private double consultationFee;
    
    public Doctor(int id, String name, double baseSalary, String specialization, double consultationFee)
    {
        super(id, name, baseSalary);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }
    
    public String getSpecialization()
    {
        return this.specialization;
    }
    
    public double getconsultationFee()
    {
        return this.consultationFee;
    }
    
    public void setSpecialization(String newspecialization)
    {
        this.specialization = newspecialization;
    }
    
    public void setConsultationFee(double newconsultationFee)
    {
        this.consultationFee = newconsultationFee;
    }
    
    @Override
    public double calculateSalary()
    {
        double baseFee = super.calculateSalary();
        double normalPayment = baseSalary  + (this.consultationFee * 30);
        return normalPayment;
    }
    
    public double calculateSalary(int emergencyCase)
    {
        double normalPayment = this.calculateSalary();
        double perEmergencyCharge = 1000;
        double emergencyBonus = emergencyCase * perEmergencyCharge;
        return normalPayment + emergencyBonus;
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Specialization: " + this.specialization + ", Consultation Fee: " + this.consultationFee + ", Salary: " + calculateSalary();
    }
}