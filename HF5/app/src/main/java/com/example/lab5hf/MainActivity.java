package com.example.lab5hf;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Collections;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    ArrayList<String> items;
    ArrayAdapter<String> adapter;
    int selectedIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.myToolbar);
        setSupportActionBar(toolbar);


        listView = findViewById(R.id.listView);

        items = new ArrayList<>();
        items.add("Alma");
        items.add("Banán");
        items.add("Körte");
        items.add("Dinnye");

        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                items);

        listView.setAdapter(adapter);

        registerForContextMenu(listView);

        listView.setOnItemLongClickListener((adapterView, view, position, id) -> {
            selectedIndex = position;
            return false;
        });
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.color_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {

        if (selectedIndex == -1) return false;

        View rowView = listView.getChildAt(selectedIndex -
                listView.getFirstVisiblePosition());

        int id = item.getItemId();

        if (id == R.id.menu_red) {
            rowView.setBackgroundColor(Color.RED);
            return true;
        } else if (id == R.id.menu_green) {
            rowView.setBackgroundColor(Color.GREEN);
            return true;
        } else if (id == R.id.menu_yellow) {
            rowView.setBackgroundColor(Color.YELLOW);
            return true;
        }

        return super.onContextItemSelected(item);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.option_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menu_sort) {
            Collections.sort(items);
            adapter.notifyDataSetChanged();
            Toast.makeText(this, "Rendezve!", Toast.LENGTH_SHORT).show();
            return true;

        } else if (id == R.id.menu_delete) {
            items.clear();
            adapter.notifyDataSetChanged();
            Toast.makeText(this, "Lista törölve!", Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

}
