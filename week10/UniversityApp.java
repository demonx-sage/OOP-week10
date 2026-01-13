package week10;

public class UniversityApp{
    public static void main(String[] args){
        
        OnlineCourse onlineCourse = new OnlineCourse(1, "Programming", 1000, 400);
        OfflineCourse offlineCourse = new OfflineCourse(1, "IS", 3000, 500);
        
        onlineCourse.displayCourse();
        offlineCourse.displayCourse();
    }
}