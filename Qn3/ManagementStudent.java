package Qn3;

public class ManagementStudent extends Student
{
    public ManagementStudent(int rollNo, String name, double marks){
        super(rollNo, name, marks);
    }

    @Override
    public String calculateResult()
    {
        return (getMarks() >= 45) ? "Passed in Management" : "Failed";
    }

    @Override
    public String calculateResult(int graceMarks)
    {
        return ((getMarks() + graceMarks) >= 45) ? "Passed" : "Failed";
    }
}