package week10;

public class OnlineCourse extends Course
{
    private double platformFee;
    
    public OnlineCourse(int courseID, String courseName, double baseFee, double platformFee)
    {
        super(courseID, courseName, baseFee);
        this.platformFee = platformFee;
    }
    
    @Override
    public double calculateFee()
    {
        return this.baseFee + this.platformFee;
    }
}