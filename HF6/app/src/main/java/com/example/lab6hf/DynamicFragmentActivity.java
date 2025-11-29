package com.example.lab6hf;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

public class DynamicFragmentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dynamic_fragment);

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.dynamicContainer, new DynamicFragmentA())
                .commit();
    }
}
