import exercise.StudentSolutionForExercise;
import exercise.StudentInformation;

import exercise.graph.Graph;
import exercise.Heuristic;
import exercise_framework.util.graph.Vertex;

import java.util.*;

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

    // Implementieren Sie hier einen Algorithmus der ueberprueft, ob der Graph azyklisch ist.
    public boolean isAcyclic(Graph g) {
        List<Integer> sortedList = new ArrayList<>();
        Map<Integer, Integer> inDegrees = new HashMap<Integer, Integer>();
        int[] vertices = g.getVertices();

        Queue<Integer> queue = new LinkedList<>();
        for (int vertex : vertices) {
            int count = g.inDegree(vertex);
            inDegrees.put(vertex, count);
            if (count == 0) {
                queue.add(vertex);
            }
        }

        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            sortedList.add(vertex);

            int[] successors = g.getSuccessors(vertex);
            for (int successor : successors) {
                int count = inDegrees.get(successor) - 1;
                inDegrees.put(successor, count);
                if (count == 0) {
                    queue.add(successor);
                }
            }
        }

        return sortedList.size() == g.numberOfVertices();
    }

//    public boolean isAcyclic(Graph g) {
//        ArrayList<Integer> deletedIds = new ArrayList<Integer>();
//        boolean result = true;
//
//        int source = -1;
//        int verticesCount = g.numberOfVertices();
//        while (result && deletedIds.size() < verticesCount) {
//            source = getNextSource(g, deletedIds);
//            if (source == -1)
//                result = false;
//
//            deletedIds.add(source);
//        }
//
//        return result;
//    }
//
//    private int getNextSource(Graph g, ArrayList<Integer> excludedIds) {
//        int result = -1;
//        int idx = -1;
//        int[] vertices = g.getVertices();
//        while (result == -1 && idx < vertices.length - 1) {
//            idx++;
//            if  (excludedIds != null && excludedIds.contains(vertices[idx]))
//                continue;
//
//            int[] predecessors = g.getPredecessors(vertices[idx]);
//            int countPredecessors = predecessors.length;
//            int idxPred = 0;
//            while (idxPred < predecessors.length) {
//                if (excludedIds != null && excludedIds.contains(predecessors[idxPred]))
//                    countPredecessors--;
//                idxPred++;
//            }
//            if (countPredecessors == 0)
//                    result = vertices[idx];
//        }
//        return result;
//    }

    // Implementieren Sie hier die erste Heuristik.
    public double heuristic1(Graph g, int vertex) {
        return g.getPredecessors(vertex).length + g.getSuccessors(vertex).length;
    }

    // Implementieren Sie hier die zweite Heuristik.
    public double heuristic2(Graph g, int vertex) {
        return g.getPredecessors(vertex).length * g.getSuccessors(vertex).length;
    }

    // Implementieren Sie hier die dritte Heuristik.
    public double heuristic3(Graph g, int vertex) {
        int countP = g.getPredecessors(vertex).length;
        int countS = g.getSuccessors(vertex).length;
        return (countP + countS) - (0.3 * Math.abs(countP - countS));
    }

    // Implementieren Sie hier optional eine vierte Heuristik.
    public double heuristic4(Graph g, int vertex) {
        return 0.0;
    }

    // Implementieren Sie hier den Greedy-Algorithmus, der eine Menge von Knoten findet ohne
    // denen der Graph azyklisch ist.
    public void greedyFeedbackVertexSet(Graph g, Heuristic h, int[] feedbackVertexSet) {
        double max = 0;
        int vMax = 0;
        int idx = 0;
        while (!g.isAcyclic() || g.getVertices().length == 0) {
            int[] vertices = g.getVertices();
            max = h.eval(g, vertices[0]);
            vMax = vertices[0];
            for (int vertex : vertices) {
                double eval = h.eval(g, vertex);
                if (eval > max) {
                    max = eval;
                    vMax = vertex;
                }
            }
            g.removeVertex(vMax);
            feedbackVertexSet[idx] = vMax;
            idx++;
        }
    }
}