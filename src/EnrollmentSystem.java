import java.util.*;

class Student
{
    int id;
    String name;
    ArrayList<String> courses = new ArrayList<>();

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class EnrollmentSystem
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        Student s = new Student(id, name);
        students.add(s);

        System.out.print("How many courses? ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter course: ");
            String course = sc.nextLine();
            s.courses.add(course);
        }

        System.out.println("\nStudent Details:");
        for (Student st : students) {
            System.out.println("ID: " + st.id);
            System.out.println("Name: " + st.name);
            System.out.println("Courses: " + st.courses);
        }
    }
}