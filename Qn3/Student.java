package Qn3;

public class Student{
   
    private int rollNo;
    private String name;
    private double marks;
    
    public Student(int rollNo, String name, double marks)
    {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    public int getRollNo()
    { 
        return rollNo; 
    }
    
    public void setRollNo(int rollNo)
    { 
        this.rollNo = rollNo; 
    }

    public String getName()
    { 
        return name; 
    }
    
    public void setName(String name)
    { 
        this.name = name; 
    }

    public double getMarks()
    { 
        return marks; 
    }
    public void setMarks(double marks)
    {
        this.marks = marks; 
    }
 
    public String calculateResult()
    {
        return (marks >= 40) ? "Pass" : "Fail";
    }

    public String calculateResult(int graceMarks)
    {
        return ((marks + graceMarks) >= 40) ? "Passed" : "Failed";
    }

    @Override
    public String toString()
    {
        return "Roll No: " + this.rollNo + ", Name: " + this.name + ", Marks: " + this.marks;
    }
}