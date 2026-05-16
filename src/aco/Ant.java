package aco;

// =====================================================
// ANT CLASS solution
// =====================================================
public class Ant {

    // Task assignment array
    int[] assignment;

    // Fitness value
    double fitness;

    // Constructor
    public Ant(int numTasks) {

        assignment = new int[numTasks];

        fitness = Double.MAX_VALUE;
    }
}
