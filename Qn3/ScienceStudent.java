package Qn3;

public class ScienceStudent extends Student{
    public ScienceStudent(int rollNo, String name, double marks)
    {
        super(rollNo, name, marks);
    }

    @Override
    public String calculateResult()
    {
        return super.calculateResult() + " in Science";
    }

    @Override
    public String calculateResult(int graceMarks)
    {
        return super.calculateResult(graceMarks) + " in Science";
    }
}