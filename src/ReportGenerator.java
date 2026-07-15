import java.util.ArrayList;

public class ReportGenerator {

    // Generate Performance Report
    public static void generateReport(ArrayList<StudentGrade> students) {

        if (students.isEmpty()) {
            System.out.println("\nNo student records found.");
            return;
        }

        double totalAverage = 0;
        double highestAverage = 0;
        double lowestAverage = 100;

        String topStudent = "";
        String lowStudent = "";

        int gradeA = 0;
        int gradeB = 0;
        int gradeC = 0;
        int gradeD = 0;
        int gradeF = 0;

        for (StudentGrade student : students) {

            double average = GradeCalculator.calculateAverage(student);
            totalAverage += average;

            if (average > highestAverage) {
                highestAverage = average;
                topStudent = student.getName();
            }

            if (average < lowestAverage) {
                lowestAverage = average;
                lowStudent = student.getName();
            }

            String grade = GradeCalculator.calculateGrade(average);

            switch (grade) {

                case "A":
                    gradeA++;
                    break;

                case "B":
                    gradeB++;
                    break;

                case "C":
                    gradeC++;
                    break;

                case "D":
                    gradeD++;
                    break;

                default:
                    gradeF++;
            }
        }

        double classAverage = totalAverage / students.size();

        System.out.println("\n========== PERFORMANCE REPORT ==========");

        System.out.println("Total Students : " + students.size());

        System.out.printf("Class Average  : %.2f\n", classAverage);

        System.out.printf("Highest Average: %.2f (%s)\n",
                highestAverage, topStudent);

        System.out.printf("Lowest Average : %.2f (%s)\n",
                lowestAverage, lowStudent);

        System.out.println("\nGrade Distribution");

        System.out.println("A : " + gradeA);
        System.out.println("B : " + gradeB);
        System.out.println("C : " + gradeC);
        System.out.println("D : " + gradeD);
        System.out.println("F : " + gradeF);

        System.out.println("========================================");
    }

}