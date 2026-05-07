import exercise.StudentSolutionForExercise;
import exercise.StudentInformation;

import java.util.Arrays;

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

    // Implementieren Sie hier Ihre Rekonstruktion aus gegebener In- und Präordnung
    public void reconstructFromInAndPreOrder(int[] inOrderTraversal, int[] preOrderTraversal, int[] reconstructedTree) {
        if (inOrderTraversal == null || preOrderTraversal == null || inOrderTraversal.length == 0 || inOrderTraversal.length != preOrderTraversal.length)
            return;
        reconstructFromInAndPreOrder(inOrderTraversal, preOrderTraversal, reconstructedTree, 0);
    }

    private void reconstructFromInAndPreOrder(int[] inOrderTraversal, int[] preOrderTraversal, int[] reconstructedTree, int index) {
        reconstructedTree[index] = preOrderTraversal[0];
        int inOrderIndex = findIndex(inOrderTraversal, reconstructedTree[index]);
        if (inOrderIndex > 0) {
            int[] inOrderLeft = Arrays.copyOfRange(inOrderTraversal, 0, inOrderIndex);
            int[] preOrderLeft = Arrays.copyOfRange(preOrderTraversal, 1, inOrderIndex + 1);
            reconstructFromInAndPreOrder(inOrderLeft, preOrderLeft, reconstructedTree, (index * 2) + 1);
        }

        if (inOrderIndex < inOrderTraversal.length - 1) {
            int[] inOrderRight = Arrays.copyOfRange(inOrderTraversal, inOrderIndex + 1, inOrderTraversal.length);
            int[] preOrderRight = Arrays.copyOfRange(preOrderTraversal, inOrderIndex + 1, preOrderTraversal.length);
            reconstructFromInAndPreOrder(inOrderRight, preOrderRight, reconstructedTree, (index * 2) + 2);
        }
    }


    // Implementieren Sie hier Ihre Rekonstruktion aus gegebener In- und Postordnung
    public void reconstructFromInAndPostOrder(int[] inOrderTraversal, int[] postOrderTraversal, int[] reconstructedTree) {
        if (inOrderTraversal == null || postOrderTraversal == null || inOrderTraversal.length == 0 || inOrderTraversal.length != postOrderTraversal.length)
            return;
        reconstructFromInAndPostOrder(inOrderTraversal, postOrderTraversal, reconstructedTree, 0);
    }

    private void reconstructFromInAndPostOrder(int[] inOrderTraversal, int[] postOrderTraversal, int[] reconstructedTree, int index) {
        reconstructedTree[index] = postOrderTraversal[postOrderTraversal.length - 1];
        int inOrderIndex = findIndex(inOrderTraversal, reconstructedTree[index]);
        if (inOrderIndex > 0) {
            int[] inOrderLeft = Arrays.copyOfRange(inOrderTraversal, 0, inOrderIndex);
            int[] preOrderLeft = Arrays.copyOfRange(postOrderTraversal, 0, inOrderIndex);
            reconstructFromInAndPostOrder(inOrderLeft, preOrderLeft, reconstructedTree, (index * 2) + 1);
        }

        if (inOrderIndex < inOrderTraversal.length - 1) {
            int[] inOrderRight = Arrays.copyOfRange(inOrderTraversal, inOrderIndex + 1, inOrderTraversal.length);
            int[] preOrderRight = Arrays.copyOfRange(postOrderTraversal, inOrderIndex, postOrderTraversal.length - 1);
            reconstructFromInAndPostOrder(inOrderRight, preOrderRight, reconstructedTree, (index * 2) + 2);
        }
    }

    public int findIndex(int[] array, int value) {
        boolean found = false;
        int index = 0;

        if (array == null || array.length == 0)
            return -1;

        while (index < array.length && !found) {
            if (value == array[index])
                found = true;
            index++;
        }

        return found ? index - 1 : -1;
    }
}
