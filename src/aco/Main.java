package aco;

import java.util.*;
import java.io.*;

// =====================================================
// MAIN CLASS start the 
// =====================================================
public class Main {

    public static void main(String[] args)
        throws IOException {

    System.out.println(
        "\n========================================"
    );

    System.out.println(
        " CLOUD TASK SCHEDULING USING ACO "
    );

    System.out.println(
        "========================================"
    );

    // Create task list
    List<CloudTask> tasks =
        new ArrayList<>();

    Random random =
        new Random();

    // Generate 20 tasks
    for (int i = 0;
         i < 20;
         i++) {

        tasks.add(
            new CloudTask(
                i,
                100 + random.nextInt(900),
                50 + random.nextInt(200),
                1 + random.nextInt(5)
            )
        );
    }

    // Create VM list
    List<VirtualMachine> vms =
        new ArrayList<>();

    // Add virtual machines
    vms.add(
        new VirtualMachine(
            0,
            1500,
            2,
            0.10
        )
    );

    vms.add(
        new VirtualMachine(
            1,
            2000,
            4,
            0.15
        )
    );

    vms.add(
        new VirtualMachine(
            2,
            3000,
            8,
            0.25
        )
    );

    vms.add(
        new VirtualMachine(
            3,
            2500,
            4,
            0.18
        )
    );

    System.out.println(
        "\nCloud Environment Created"
    );

    System.out.println(
        "Tasks: " + tasks.size()
    );

    System.out.println(
        "VMs: " + vms.size()
    );

    // Run ACO algorithm
    ImprovedACO aco =
        new ImprovedACO(tasks, vms);

    aco.runACO();

    System.out.println(
        "\nPROJECT COMPLETED SUCCESSFULLY!"
    );
    }
}
