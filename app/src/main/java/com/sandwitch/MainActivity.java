package com.sandwitch;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.sandwitch.data.MachineConfig;
import com.sandwitch.model.Machine;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView machinesList;
    private Button discoverButton;
    private List<Machine> machines;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        // Initialize views
        machinesList = findViewById(R.id.machines_list);
        discoverButton = findViewById(R.id.btn_discover);
        
        // Load default machines
        machines = new ArrayList<>(MachineConfig.getDefaultMachines());
        
        // Setup ListView adapter
        ArrayAdapter<Machine> adapter = new ArrayAdapter<>(
            this,
            android.R.layout.simple_list_item_1,
            machines
        );
        machinesList.setAdapter(adapter);
        
        // Discover button listener
        discoverButton.setOnClickListener(v -> discoverMachines());
    }
    
    private void discoverMachines() {
        // TODO: Implement discovery functionality
    }
}
