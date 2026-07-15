public class GradeCalculator {

    // Calculate Average
    public static double calculateAverage(StudentGrade student) {

        double total = student.getMath()
                + student.getScience()
                + student.getEnglish()
                + student.getHistory()
                + student.getComputer();

        return total / 5;
    }

    // Find Highest Mark
    public static double findHighestMark(StudentGrade student) {

        double highest = student.getMath();

        if (student.getScience() > highest)
            highest = student.getScience();

        if (student.getEnglish() > highest)
            highest = student.getEnglish();

        if (student.getHistory() > highest)
            highest = student.getHistory();

        if (student.getComputer() > highest)
            highest = student.getComputer();

        return highest;
    }

    // Find Lowest Mark
    public static double findLowestMark(StudentGrade student) {

        double lowest = student.getMath();

        if (student.getScience() < lowest)
            lowest = student.getScience();

        if (student.getEnglish() < lowest)
            lowest = student.getEnglish();

        if (student.getHistory() < lowest)
            lowest = student.getHistory();

        if (student.getComputer() < lowest)
            lowest = student.getComputer();

        return lowest;
    }

    // Calculate Grade
    public static String calculateGrade(double average) {

        if (average >= 90)
            return "A";
        else if (average >= 80)
            return "B";
        else if (average >= 70)
            return "C";
        else if (average >= 60)
            return "D";
        else
            return "F";
    }
}