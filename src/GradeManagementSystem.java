import java.util.ArrayList;
import java.util.Scanner;

public class GradeManagementSystem {

    static Scanner scanner = new Scanner(System.in);

    static ArrayList<StudentGrade> students = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n=====================================");
            System.out.println("     GRADE MANAGEMENT SYSTEM");
            System.out.println("=====================================");

            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Calculate Grades");
            System.out.println("5. Generate Report");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice : ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    calculateGrades();
                    break;

                case 5:
                    ReportGenerator.generateReport(students);
                    break;

                case 6:
                    System.out.println("\nThank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

    }
    // Add Student
    public static void addStudent() {

        System.out.println("\n===== ADD STUDENT =====");

        System.out.print("Enter Roll Number : ");
        int rollNo = scanner.nextInt();
        scanner.nextLine();

        // Check duplicate Roll Number
        for (StudentGrade student : students) {
            if (student.getRollNo() == rollNo) {
                System.out.println("Roll Number already exists!");
                return;
            }
        }

        System.out.print("Enter Student Name : ");
        String name = scanner.nextLine();

        System.out.println("\nEnter Marks (0 - 100)");

        System.out.print("Math : ");
        double math = getValidMark();

        System.out.print("Science : ");
        double science = getValidMark();

        System.out.print("English : ");
        double english = getValidMark();

        System.out.print("History : ");
        double history = getValidMark();

        System.out.print("Computer : ");
        double computer = getValidMark();

        StudentGrade student = new StudentGrade(
                rollNo,
                name,
                math,
                science,
                english,
                history,
                computer
        );

        students.add(student);

        System.out.println("\nStudent Added Successfully.");
    }

    // Validate Marks
    public static double getValidMark() {

        double mark;

        while (true) {

            mark = scanner.nextDouble();

            if (mark >= 0 && mark <= 100) {
                return mark;
            }

            System.out.print("Invalid Marks! Enter between 0 and 100 : ");
        }

    }
    // View All Students
    public static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("\nNo Student Records Found.");
            return;
        }

        System.out.println("\n================ STUDENT DETAILS ================");

        for (StudentGrade student : students) {

            double average = GradeCalculator.calculateAverage(student);
            String grade = GradeCalculator.calculateGrade(average);

            System.out.println("-------------------------------------------");
            System.out.println("Roll Number : " + student.getRollNo());
            System.out.println("Name        : " + student.getName());

            System.out.println("Math        : " + student.getMath());
            System.out.println("Science     : " + student.getScience());
            System.out.println("English     : " + student.getEnglish());
            System.out.println("History     : " + student.getHistory());
            System.out.println("Computer    : " + student.getComputer());

            System.out.printf("Average     : %.2f\n", average);
            System.out.println("Grade       : " + grade);
        }
    }

    // Search Student
    public static void searchStudent() {

        if (students.isEmpty()) {
            System.out.println("\nNo Student Records Found.");
            return;
        }

        System.out.print("\nEnter Roll Number : ");

        int rollNo = scanner.nextInt();

        for (StudentGrade student : students) {

            if (student.getRollNo() == rollNo) {

                double average = GradeCalculator.calculateAverage(student);
                String grade = GradeCalculator.calculateGrade(average);

                System.out.println("\n========== STUDENT DETAILS ==========");

                System.out.println("Roll Number : " + student.getRollNo());
                System.out.println("Name        : " + student.getName());

                System.out.println("Math        : " + student.getMath());
                System.out.println("Science     : " + student.getScience());
                System.out.println("English     : " + student.getEnglish());
                System.out.println("History     : " + student.getHistory());
                System.out.println("Computer    : " + student.getComputer());

                System.out.printf("Average     : %.2f\n", average);
                System.out.println("Grade       : " + grade);

                return;
            }

        }

        System.out.println("Student Not Found.");

    }
    // Calculate Grades
    public static void calculateGrades() {

        if (students.isEmpty()) {
            System.out.println("\nNo Student Records Found.");
            return;
        }

        System.out.println("\n========== STUDENT GRADES ==========");

        for (StudentGrade student : students) {

            double average = GradeCalculator.calculateAverage(student);

            String grade = GradeCalculator.calculateGrade(average);

            double highest = GradeCalculator.findHighestMark(student);

            double lowest = GradeCalculator.findLowestMark(student);

            System.out.println("--------------------------------------");
            System.out.println("Roll Number : " + student.getRollNo());
            System.out.println("Name        : " + student.getName());

            System.out.printf("Average     : %.2f\n", average);
            System.out.printf("Highest     : %.2f\n", highest);
            System.out.printf("Lowest      : %.2f\n", lowest);

            System.out.println("Grade       : " + grade);
        }

    }

}
