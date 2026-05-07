import exercise.StudentSolutionForExercise;
import exercise.StudentInformation;
import exercise_framework.util.solver.Solver;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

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

    // Implementieren Sie hier Ihre Lösung mit der Polynomialzeitreduktion.
    public boolean findExactCover(boolean[][] sets, Solver solver, boolean[] chosenSets) {
        if (sets.length == 0 || sets[0].length == 0) return false;

        ArrayList<String> clausels = new ArrayList<>();
        for (int idxU = 0; idxU < sets[0].length; idxU++) {
            LinkedList<Integer> trueCs = new LinkedList<>();
            for (int idxC = 0; idxC < sets.length; idxC++) {
                if (sets[idxC][idxU])
                    trueCs.add(idxC + 1);  // find all subsets that contains current var
            }

            if (trueCs.isEmpty()) return false; // No Subset C contains this variable

            StringBuilder sb = new StringBuilder();
            Iterator<Integer> iter = trueCs.iterator();
            while (iter.hasNext()) { // create Or-Clausel with every C that contains var
                sb.append(iter.next());
                if (iter.hasNext())
                    sb.append(' ');
                else
                    sb.append(" 0\n");
            }
            clausels.add(sb.toString());

            if (trueCs.size() >= 2) { // if true, create negative Or-Clausel for every variable pair, because only one clausel is allowed to be true
                for (int i = 0; i < trueCs.size(); i++)
                    for (int j = i + 1; j < trueCs.size(); j++)
                        clausels.add(String.format("-%d -%d 0\n", trueCs.get(i), trueCs.get(j)));
            }
        }

        StringBuilder dimacs = new StringBuilder();
        dimacs.append(String.format("p cnf %d %d\n", sets.length, clausels.size()));
        for (var c : clausels)
            dimacs.append(c);

        String satResult = solver.solve(dimacs.toString());
        if (!satResult.isEmpty() && !satResult.startsWith("Parsing error")) {
            String[] vars = satResult.split(" ");
            for (var v : vars) {
                int cIdx = Integer.parseInt(v) - 1;
                if (cIdx >= 0)
                    chosenSets[cIdx] = true;
            }
            return true;
        }

        return false;
    }    
}
