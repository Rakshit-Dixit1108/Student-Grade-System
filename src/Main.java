package src;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("      STUDENT GRADE SYSTEM");
        System.out.println("================================");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        String rollNumber = sc.nextLine();

        int[] marks = new int[5];

        System.out.println("\nEnter marks for 5 subjects:");

        for (int i = 0; i < 5; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();

            while (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Marks must be between 0 and 100.");
                System.out.print("Enter again: ");
                marks[i] = sc.nextInt();
            }
        }

        Student student = new Student(name, rollNumber, marks);

        student.displayResult();

        sc.close();
    }
}