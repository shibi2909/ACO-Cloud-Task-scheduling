package aco;

// =====================================================
// VIRTUAL MACHINE CLASS stores vm details
// =====================================================
public class VirtualMachine {

    // VM ID
    int id;

    // VM processing speed
    double mips;

    // Number of cores
    int cores;

    // Cost per hour
    double costPerHour;

    // Constructor
    public VirtualMachine(int id,
                          double mips,
                          int cores,
                          double costPerHour) {

        this.id = id;
        this.mips = mips;
        this.cores = cores;
        this.costPerHour = costPerHour;
    }
}
