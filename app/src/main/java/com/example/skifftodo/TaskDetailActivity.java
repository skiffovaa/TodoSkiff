package com.example.skifftodo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class TaskDetailActivity extends AppCompatActivity {
    private TextView textTaskName, textPriority, textStatus;
    private Button btnEdit, btnDelete;
    private DatabaseHelper dbHelper;
    private int taskId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_detail);

        dbHelper = new DatabaseHelper(this);
        taskId = getIntent().getIntExtra("task_id", -1);

        initViews();
        loadTaskDetails();
        setupListeners();
    }

    private void initViews() {
        textTaskName = findViewById(R.id.textTaskName);
        textPriority = findViewById(R.id.textPriority);
        textStatus = findViewById(R.id.textStatus);
        btnEdit = findViewById(R.id.btnEdit);
        btnDelete = findViewById(R.id.btnDelete);
    }

    private void loadTaskDetails() {
        if (taskId != -1) {
            Task task = dbHelper.getTask(taskId);
            textTaskName.setText(task.getName());
            textPriority.setText(task.getPriority());
            textStatus.setText(task.isCompleted() ? "Выполнено" : "Не выполнено");
        }
    }

    private void setupListeners() {
        btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(TaskDetailActivity.this, "Редактирование (в разработке)", Toast.LENGTH_SHORT).show();
            }
        });

        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dbHelper.deleteTask(taskId);
                Toast.makeText(TaskDetailActivity.this, "Задача удалена", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}