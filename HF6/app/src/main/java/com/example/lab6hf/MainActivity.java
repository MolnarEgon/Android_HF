package com.example.lab6hf;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements AddTaskFragment.TaskAddListener {

    public static ArrayList<String> tasks = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, new ListFragment())
                .commit();
    }

    @Override
    public void onTaskAdded(String task) {
        tasks.add(task);

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, new ListFragment())
                .commit();
    }
}

