package com.example.lab6hf;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

public class AddTaskFragment extends Fragment {

    public interface TaskAddListener {
        void onTaskAdded(String task);
    }

    TaskAddListener listener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        listener = (TaskAddListener) context;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_addtask, container, false);

        EditText input = v.findViewById(R.id.inputTask);
        Button saveBtn = v.findViewById(R.id.buttonSave);

        saveBtn.setOnClickListener(view -> {
            String task = input.getText().toString().trim();
            if (!task.isEmpty()) {
                listener.onTaskAdded(task);
            }
        });

        return v;
    }
}
