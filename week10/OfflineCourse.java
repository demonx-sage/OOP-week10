package week10;

public class OfflineCourse extends Course
{
    private double labFee;
    
    public OfflineCourse(int courseID, String courseName, double baseFee, double labFee)
    {
        super(courseID, courseName, baseFee);
        this.labFee = labFee;
    }
    
    @Override
    public double calculateFee()
    {
        return this.baseFee + this.labFee;
    }
}