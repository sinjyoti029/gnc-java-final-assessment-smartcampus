class Students
{
    int studentId;
    String name;
    String email;

    Students(int studentId, String name, String email)
    {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
    }

    public void displayStudentInfo()
    {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
    }
}

public class StudentManagement
{
    public static void main(String args[])
    {
        Students student1 = new Students(210, "Singh Jyoti", "sinjyoti029@gamil.com");
        student1.displayStudentInfo();
    }
}