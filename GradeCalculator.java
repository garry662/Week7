package week7;

public class GradeCalculator {

    public static double calculateAverage(double grade1, double grade2, double grade3) {
        return (grade1 + grade2 + grade3) / 3;
    }

    public static void main(String[] args) {
        double avg = calculateAverage(80, 70, 90);
        System.out.println("Average Grade: " + avg);
    }
}

