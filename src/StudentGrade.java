public class StudentGrade {

    private int rollNo;
    private String name;

    private double math;
    private double science;
    private double english;
    private double history;
    private double computer;

    public StudentGrade(int rollNo, String name,
                        double math,
                        double science,
                        double english,
                        double history,
                        double computer) {

        this.rollNo = rollNo;
        this.name = name;
        this.math = math;
        this.science = science;
        this.english = english;
        this.history = history;
        this.computer = computer;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public double getMath() {
        return math;
    }

    public double getScience() {
        return science;
    }

    public double getEnglish() {
        return english;
    }

    public double getHistory() {
        return history;
    }

    public double getComputer() {
        return computer;
    }
}