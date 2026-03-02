package com.example.skifftodo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ListView listViewTasks;
    private Button btnAll, btnActive, btnCompleted, btnAddTask;
    private DatabaseHelper dbHelper;
    private TaskAdapter adapter;
    private List<Task> tasks;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        initViews();
        setupListeners();
        loadTasks("all");
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTasks("all");
    }

    private void initViews() {
        listViewTasks = findViewById(R.id.listViewTasks);
        btnAll = findViewById(R.id.btnAll);
        btnActive = findViewById(R.id.btnActive);
        btnCompleted = findViewById(R.id.btnCompleted);
        btnAddTask = findViewById(R.id.btnAddTask);
    }

    private void setupListeners() {
        btnAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadTasks("all");
            }
        });

        btnActive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadTasks("active");
            }
        });

        btnCompleted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadTasks("completed");
            }
        });

        btnAddTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, NewTaskActivity.class);
                startActivity(intent);
            }
        });
    }

    private void loadTasks(String filter) {
        switch (filter) {
            case "all":
                tasks = dbHelper.getAllTasks();
                break;
            case "active":
                tasks = dbHelper.getTasksByStatus(false);
                break;
            case "completed":
                tasks = dbHelper.getTasksByStatus(true);
                break;
        }
        adapter = new TaskAdapter(this, tasks, dbHelper);
        listViewTasks.setAdapter(adapter);
    }

    public void openTaskDetail(int taskId) {
        Intent intent = new Intent(MainActivity.this, TaskDetailActivity.class);
        intent.putExtra("task_id", taskId);
        startActivity(intent);
    }
}