package aco;

// =====================================================
// CLOUD TASK CLASS stores the task detiails
public class CloudTask {

    // Task ID
    int id;
    

    // Task execution length
    double length;

    // Task deadline
    int deadline;

    // Task priority
    int priority;

    // Constructor
    public CloudTask(int id,
                     double length,
                     int deadline,
                     int priority) {

        this.id = id;
        this.length = length;
        this.deadline = deadline;
        this.priority = priority;
    }
}
