package com.example.skifftodo;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.TextView;
import java.util.List;

public class TaskAdapter extends ArrayAdapter<Task> {
    private Context context;
    private List<Task> tasks;
    private DatabaseHelper dbHelper;

    public TaskAdapter(Context context, List<Task> tasks, DatabaseHelper dbHelper) {
        super(context, 0, tasks);
        this.context = context;
        this.tasks = tasks;
        this.dbHelper = dbHelper;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.task_item, parent, false);
        }

        final Task task = tasks.get(position);

        CheckBox checkBox = convertView.findViewById(R.id.checkBoxTask);
        TextView textView = convertView.findViewById(R.id.textTaskName);

        textView.setText(task.getName());
        checkBox.setChecked(task.isCompleted());

        checkBox.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                task.setCompleted(!task.isCompleted());
                dbHelper.updateTask(task);
                notifyDataSetChanged();
            }
        });

        convertView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (context instanceof MainActivity) {
                    ((MainActivity) context).openTaskDetail(task.getId());
                }
            }
        });

        return convertView;
    }
}