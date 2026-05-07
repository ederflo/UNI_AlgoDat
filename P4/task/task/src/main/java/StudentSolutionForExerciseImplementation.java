import exercise.StudentSolutionForExercise;
import exercise.StudentInformation;

import exercise_framework.StudentSolution;
import exercise.helper.ChainElement;
import exercise.helper.HashTable;
import exercise.helper.HashTableWithChaining;
import exercise.helper.Probe;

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

    // Implementieren Sie hier Ihre Lösung für Verkettung der Überläufer
    public void insertVerkettung(HashTableWithChaining t, ChainElement chainElement, int m) {
        int tablePos = chainElement.getKey() % m;
        if (t.containsNoChainElement(tablePos)) {
            t.insertChainElement(chainElement, tablePos);
        } else {
            ChainElement current = t.get(tablePos);
            chainElement.setNext(current);
            t.replaceChainElement(chainElement, tablePos);
        }
    }

    // Implementieren Sie hier Ihre Lösung für die lineare Sondierung
    public int linearesSondieren(int key, int i, int m) {
        int h1 = key % m;
        return (h1 + i) % m;
    }

    // Implementieren Sie hier Ihre Lösung für die quadratische Sondierung
    public int quadratischesSondieren(int key, int i, int m) {
        int h1 = key % m;
        int offset = (int)(0.5 * i + 0.5 * i * i);
        return(h1 + offset) % m;
    }

    // Implementieren Sie hier Ihre Lösung für Double Hashing
    public int doubleHashing(int key, int i, int m) {
        int h1 = key % m;
        int h2 = 1 + (key % 5);
        return (h1 + i * h2) % m;
    }

    // Implementieren Sie hier Ihre Lösung für die Insert-Methode
    public void insert(HashTable t, Probe p, int key, int m) {
        boolean inserted = false;
        int idx = 0;
        while (!inserted && idx < m) {
            int tablePos = p.evaluate(key, idx);
            if (t.isFree(tablePos)) {
                t.insert(key, tablePos);
                inserted = true;
            }
            idx++;
        }
    }

    // Implementieren Sie hier Ihre Lösung für Verbesserung nach Brent
    public void insertVerbesserungNachBrent(HashTable t, int key, int m) {
        int j = key % m;

        while(!t.isFree(j)) {
            int h2 = 1 + (key % 5);
            int j1 = (j + h2) % m;

            int usedKey = t.get(j);
            int usedH2 = 1 + (usedKey % 5);
            int j2 = (j + usedH2) % m;

            if (t.isFree(j1) || !t.isFree(j2)) {
                j = j1;
            } else {
                t.replace(key, j);
                key = usedKey;
                j = j2;
                break;
            }
        }

        if (t.isFree(j))
            t.insert(key, j);
    }
}
