package Qn1;

public class Person{
    private int id;
    private String name;
    protected double baseSalary;
    
    public Person(int id, String name, double baseSalary)
    {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }
    
    public void setId(int newid)
    {
        this.id = newid;
    }
    
    public void setName(String name)
    {
        this.name = name;
    }
    
    public int getId()
    {
        return this.id;
    }
    
    public String getName()
    {
        return this.name;
    }
    
    public double calculateSalary()
    {
        return this.baseSalary;
    }
    
    @Override
    public String toString()
    {
        return "ID: " + this.id + ", Name: " + this.name;
    }
}