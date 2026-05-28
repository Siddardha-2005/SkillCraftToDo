package com.my.skillcrafttodo;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // UI elements component tracking initialization
    private EditText taskInput;
    private Button addButton;
    private ListView taskListView;

    // Data Storage lists and Adapters configuration
    private ArrayList<String> taskList;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Structural Binding Framework connections
        taskInput = findViewById(R.id.taskInput);
        addButton = findViewById(R.id.addButton);
        taskListView = findViewById(R.id.taskListView);

        // 2. Data dynamic structure memory processing allocation
        taskList = new ArrayList<>();

        // Android system default list data pipeline framework engine setup
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, taskList);
        taskListView.setAdapter(adapter);

        // 3. Operational action event button click handler registry logic
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String taskText = taskInput.getText().toString().trim();

                // Validation tracking block check rule checks
                if (!taskText.isEmpty()) {
                    taskList.add(taskText); // Add string data stream processing
                    adapter.notifyDataSetChanged(); // Live user display screen updates grid refresh
                    taskInput.setText(""); // Input clean state clearing logic
                } else {
                    Toast.makeText(MainActivity.this, "Please enter a task!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // 4. Custom Task removal operation frame loop sequence (Long Press item delete control)
        taskListView.setOnItemLongClickListener((parent, view, position, id) -> {
            taskList.remove(position); // Remove internal selected item data processing tracking index
            adapter.notifyDataSetChanged(); // Automatic list reload display matrix layout data sync
            Toast.makeText(MainActivity.this, "Task Deleted Successfully", Toast.LENGTH_SHORT).show();
            return true;
        });
    }
}