class Student
{
    String CourseId; 
    String CourseName;
    double fee;

    Student(String CourseId, String CourseName, double fee)
    {
        this.CourseId = CourseId;
        this.CourseName = CourseName;
        this.fee = fee;
    }

    public void displayCourseInfo()

    {
        System.out.println("Course ID:" + CourseId);
        System.out.println("Course Name:" + CourseName);
        System.out.println("Course Fee:" + fee);
    }
}

public class CourseManagement
{
    public static void main(String args[])
    {
        Student course1 = new Student("CSE101", "Computer Science-DS", 464000.0);
        course1.displayCourseInfo();
    }
}