import exercise.StudentSolutionForExercise;
import exercise.StudentInformation;
import exercise.CLCSInstance;
import exercise.DynamicProgrammingTable;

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

    // Implementieren Sie hier Ihre Lösung für isFeasible()
    public boolean isFeasible(CLCSInstance instance, char[] solution) {
        if (!instance.isFeasibleLCS(solution))
            return false;

        char[] sp = instance.getSp();
        if (sp.length == 0)
            return true;

        int idx = 0;
        int solutionIdx = 0;
        boolean failed = false;
        while (idx < sp.length && !failed) {
            int pos = CLCSInstance.getNextOccurence(solution, sp[idx], solutionIdx);
            if (pos >= solution.length)
                failed = true;
            idx++;
            solutionIdx = pos + 1;
        }

        return !failed;
    }


    // Implementieren Sie hier Ihre Lösung für die Erstellung der Tabelle für die Dynamische Programmierung
    public void computeDynamicProgrammingTable(CLCSInstance instance, DynamicProgrammingTable table) {
        char[] sp = instance.getSp();
        for (int k = 0; k < sp.length; k++) {
            char[] s1 = instance.getS1();
            char[] s2 = instance.getS2();
            for (int i = 0; i < s1.length; i++) {
                for (int j = 0; j < s2.length; j++) {
                    if ((i == 0 || j == 0) && k == 0) {
                        table.set(k, i, j, 0);
                    } else if ((i == 0 || j == 0) && k != 0) {
                        table.set(k, i, j, -1);
                    } else {
                        char cs1 = s1[i - 1];
                        char cs2 = s2[j - 1];

                        if (cs1 == cs2) {
                            
                        }
                    }
                }
            }
        }
    }


    // Implementieren Sie hier Ihre Lösung für das Backtracking im CLCS
    public char[] backtrackingCLCS(CLCSInstance instance, DynamicProgrammingTable table) {
        return null;
    }


    // Implementieren Sie hier Ihre Lösung für das Backtracking im LCS
    public char[] backtrackingLCS(CLCSInstance instance, DynamicProgrammingTable table) {
        return null;
    }
}
