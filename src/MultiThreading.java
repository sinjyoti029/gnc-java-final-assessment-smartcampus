class EnrollmentThread extends Thread {

    String studentName;

    EnrollmentThread(String name) {
        studentName = name;
    }

    public void run() {
        System.out.println("Enrollment for " + studentName);

        try {
            Thread.sleep(2000);
        } catch (Exception e) {}

        System.out.println("Enrollment completed for " + studentName);
    }
}

public class MultiThreading{
    public static void main(String[] args) {

        EnrollmentThread t1 = new EnrollmentThread("Singh Jyoti");

        t1.start();

        System.out.println("Main process running...");
    }
}