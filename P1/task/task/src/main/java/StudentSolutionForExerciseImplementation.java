import exercise.StudentSolutionForExercise;
import exercise.StudentInformation;
import exercise.Point;
import exercise.ClosestPair;

/**
 * A class intended for students to implement their solutions in.
 */
public class StudentSolutionForExerciseImplementation implements StudentSolutionForExercise {

    /**
     * Collects and returns information about the student working on solving the instance sets.
     * This method is called automatically.
     * @return First name, last name, and matriculation number collected in a {@link StudentInformation} instance.
     */
    public StudentInformation provideStudentInformation() {
        return new StudentInformation(
                "Florian", // Vorname
                "Eder", // Nachname
                "12419990" // Matrikelnummer
        );
    }

    // Implementieren Sie hier Ihre Lösung für die Maximumsuche
    public int findMax(int[] numbers) {
        if (numbers == null || numbers.length == 0)
            return 0;
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++)
            if (numbers[i] > max)
                max = numbers[i];
        return max;
    }

    // Implementieren Sie hier Ihre Lösung für das dichteste Punktepaar
    public void findClosestPair(Point[] points, ClosestPair closestPair) {
        Point currentPoint = points[0];
        double currentMinDistance = calcDistance(currentPoint, points[1]);
        closestPair.setPoint1(currentPoint);
        closestPair.setPoint2(points[1]);
        for (int i = 0; i < points.length - 1; i++) {
            for (int j = i + 1; j < points.length; j++) {
                double distance = calcDistance(points[i], points[j]);
                if (distance < currentMinDistance) {
                    currentMinDistance = distance;
                    closestPair.setPoint1(points[i]);
                    closestPair.setPoint2(points[j]);
                }
            }
        }
    }

    private double calcDistance(Point point1, Point point2) {
        return Math.sqrt(Math.pow(point1.getX() - point2.getX(), 2) + Math.pow(point1.getY() - point2.getY(), 2));
    }

    // Implementieren Sie hier Ihre Lösung für die Teilsummen
    public boolean hasSubsetSum(int sum, int[] numbers) {
        boolean result = false;
        if (numbers == null || numbers.length == 0)
            return sum == 0;

        int subsetSum = 0;
        int idx = 1;
        while (!result && idx < (int) Math.pow(2, numbers.length)) {
            subsetSum = 0;
            for (int j = 0; j < numbers.length; j++) {
                if ((idx & (1 << j)) != 0)
                    subsetSum += numbers[j];
            }
            if (subsetSum == sum)
                result = true;
            idx++;
        }

        return result;
    }
}