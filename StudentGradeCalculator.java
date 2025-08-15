import java.util.Scanner;

class Student {
    private String name;
    private int[] marks;
    private int totalMarks;
    private double percentage;
    private char grade;

    public Student(String name, int subjectCount) {
        this.name = name;
        marks = new int[subjectCount];
    }

    public void enterMarks() {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < marks.length; i++) {
            System.out.print("Enter marks for Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }
    }

    public void calculateResults() {
        totalMarks = 0;
        for (int mark : marks) {
            totalMarks += mark;
        }
        percentage = (double) totalMarks / marks.length;
        if (percentage >= 90) grade = 'A';
        else if (percentage >= 75) grade = 'B';
        else if (percentage >= 60) grade = 'C';
        else if (percentage >= 40) grade = 'D';
        else grade = 'F';
    }

    public void displayResults() {
        System.out.println("\n----- Student Report Card -----");
        System.out.println("Name: " + name);
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Percentage: " + String.format("%.2f", percentage) + "%");
        System.out.println("Grade: " + grade);
        System.out.println("-------------------------------");
    }
}

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Student Grade Calculator ===");
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter number of subjects: ");
        int subjectCount = sc.nextInt();

        Student student = new Student(name, subjectCount);
        student.enterMarks();
        student.calculateResults();
        student.displayResults();
    }
}
