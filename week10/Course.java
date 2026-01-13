package week10;

public class Course
{
    private int courseID;
    private String courseName;
    protected double baseFee;
    
    public Course(int courseID, String courseName, double baseFee)
    {
        this.courseID = courseID;
        this.courseName = courseName;
        this.baseFee = baseFee;
    }
    
    //getters and setters method
    public void setCourse(int newID)
    {
        this.courseID = newID;
    }
    
    public int getCourseID()
    {
        return this.courseID;
    }
    
    public void setCourseName(String courseName)
    {
        this.courseName = courseName;
    }
    
    public String getCourseName()
    {
        return this.courseName;
    }
        
    public double calculateFee()
    {
        return this.baseFee;
    }
    
    //method overriding compile time polymorphism
    public double calculateFee(double discountAmount)
    {
        return this.baseFee - discountAmount;
    }
    
    public void displayCourse()
    {
        System.out.println("Course ID: "+ this.courseID);
        System.out.println("Course Name: "+ this.courseName);
    }
}