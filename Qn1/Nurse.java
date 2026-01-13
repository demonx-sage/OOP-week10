package Qn1;

public class Nurse extends Person{
    private String shift;
    private double extraAllowance;
    
    public Nurse(int id, String name, double baseSalary, String shift, double extraAllowance)
    {
        super(id, name, baseSalary);
        this.shift = shift;
        this.extraAllowance = extraAllowance;
    }
    
    public String getShift()
    {
        return this.shift;
    }
    
    public double getExtraAllowance()
    {
        return this.extraAllowance;
    }
    
    public void setShift(String newshift)
    {
        this.shift = newshift;
    }
    
    public void setExtraAllowance(double newextraAllowance)
    {
        this.extraAllowance = newextraAllowance;
    }
    
    @Override
    public double calculateSalary() {
        double baseSalary = 30000; 
        return baseSalary + extraAllowance;
    }

    @Override
    public String toString() {
        return super.toString() + ", Shift: " + this.shift + ", Extra Allowance: " + this.extraAllowance + ", Salary: " + calculateSalary();
    }
}