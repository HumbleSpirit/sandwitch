package com.sandwitch.data;

import com.sandwitch.model.Machine;
import java.util.ArrayList;
import java.util.List;

/**
 * Default machine configurations
 */
public class MachineConfig {
    
    public static List<Machine> getDefaultMachines() {
        List<Machine> machines = new ArrayList<>();
        
        // Linux machine
        Machine linuxMachine = new Machine(
            "machine_1",
            "Linux Server",
            "192.168.178.130",
            "d4:be:d9:b7:e1:0c",
            Machine.MachineType.LINUX,
            "user"
        );
        linuxMachine.setDefault(true);
        linuxMachine.setSshPassword("password");
        machines.add(linuxMachine);
        
        // Windows machine
        Machine windowsMachine = new Machine(
            "machine_2",
            "Windows PC",
            "192.168.178.20",
            "38:F3:AB:8C:8D:79",
            Machine.MachineType.WINDOWS,
            "Administrator"
        );
        windowsMachine.setDefault(true);
        windowsMachine.setSshPassword("password");
        machines.add(windowsMachine);
        
        return machines;
    }
}
