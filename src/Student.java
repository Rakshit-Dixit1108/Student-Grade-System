package src;
public class Student {
    private String name;
    private String rollNumber;
    private int[] marks;

    public Student(String name, String rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public int calculateTotal() {
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        return total;
    }

    public double calculatePercentage() {
        return calculateTotal() / 5.0;
    }

    public String calculateGrade() {
        double percentage = calculatePercentage();

        if (percentage >= 90) {
            return "A+";
        } else if (percentage >= 80) {
            return "A";
        } else if (percentage >= 70) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else if (percentage >= 50) {
            return "D";
        } else if (percentage >= 40) {
            return "E";
        } else {
            return "F";
        }
    }

    public String getResult() {
        for (int mark : marks) {
            if (mark < 33) {
                return "FAIL";
            }
        }

        return "PASS";
    }

    public void displayResult() {
        System.out.println("\n========== STUDENT RESULT ==========");
        System.out.println("Name       : " + name);
        System.out.println("Roll Number: " + rollNumber);

        System.out.println("\nMarks:");
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Subject " + (i + 1) + " : " + marks[i]);
        }

        System.out.println("------------------------------------");
        System.out.println("Total      : " + calculateTotal() + "/500");
        System.out.printf("Percentage : %.2f%%\n", calculatePercentage());
        System.out.println("Grade      : " + calculateGrade());
        System.out.println("Result     : " + getResult());
        System.out.println("====================================");
    }
}