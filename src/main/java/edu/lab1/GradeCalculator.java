package edu.lab1;

/**
 * GradeCalculator - Calculates average score and classifies student academic performance.
 *
 * Features:
 *  - Loop: iterates through the scores array to compute the sum (calculateAverage)
 *  - Branch: classifies performance based on the average score (classify)
 */
public class GradeCalculator {

    /**
     * Calculates the average of the given scores.
     *
     * @param scores array of scores, each in [0, 10]
     * @return the average score, or 0.0 if the array is null/empty
     */
    public double calculateAverage(double[] scores) {
        if (scores == null || scores.length == 0) {
            return 0.0;
        }

        double sum = 0.0;
        for (double score : scores) {   // loop
            sum += score;
        }
        return sum / scores.length;
    }

    /**
     * Classifies academic performance based on a 10-point scale.
     *
     * @param average the average score in [0, 10]
     * @return classification label
     */
    public String classify(double average) {
        if (average >= 9.0) {           // branch 1: Excellent
            return "Xuat sac";
        } else if (average >= 8.0) {    // branch 2: Good
            return "Gioi";
        } else if (average >= 6.5) {    // branch 3: Fair
            return "Kha";
        } else if (average >= 5.0) {    // branch 4: Average
            return "Trung binh";
        } else {                        // branch 5: Poor
            return "Yeu";
        }
    }

    /**
     * Entry point - demonstrates the program with a sample set of scores.
     */
    public static void main(String[] args) {
        GradeCalculator calc = new GradeCalculator();

        double[] scores = {8.5, 9.0, 7.5, 6.0, 8.0};

        double avg = calc.calculateAverage(scores);
        String rank = calc.classify(avg);

        System.out.println("Danh sach diem:");
        for (int i = 0; i < scores.length; i++) {
            System.out.println("  Mon " + (i + 1) + ": " + scores[i]);
        }
        System.out.printf("Diem trung binh: %.2f%n", avg);
        System.out.println("Xep loai: " + rank);
    }
}
