import java.util.*;

public class ExceptionHandling {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.println("Student ID: " + id);
            System.out.println("Student Name: " + name);
        }

        catch (InputMismatchException e) {
            System.out.println("Invalid ID!!!");
        }

        catch (Exception e) {
            System.out.println("Error 404!.");
        }

        finally {
            System.out.println("The End of Program.");
        }
    }
}