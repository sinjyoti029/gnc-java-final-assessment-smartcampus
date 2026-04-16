import java.util.Scanner;

class Student {
    int id;
    String name;
    String[] course = new String[5];
    int count = 0;
}

public class MenuDriven {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student[] s = new Student[5];
        int n = 0;

        while (true) {
            System.out.println("1.Add  2.Enroll  3.View  4.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                s[n] = new Student();
                System.out.print("ID: ");
                s[n].id = sc.nextInt();
                sc.nextLine();
                System.out.print("Name: ");
                s[n].name = sc.nextLine();
                n++;
            }

            else if (ch == 2) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                for (int i = 0; i < n; i++) {
                    if (s[i].id == id) {
                        System.out.print("Course: ");
                        s[i].course[s[i].count++] = sc.nextLine();
                    }
                }
            }

            else if (ch == 3) {
                for (int i = 0; i < n; i++) {
                    System.out.print(s[i].name + ": ");
                    for (int j = 0; j < s[i].count; j++) {
                        System.out.print(s[i].course[j] + " ");
                    }
                    System.out.println();
                }
            }

            else if (ch == 4) {
                break;
            }
        }
    }
}