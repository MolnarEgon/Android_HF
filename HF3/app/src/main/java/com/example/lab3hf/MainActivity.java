package com.example.lab3hf;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editTextEmail, editTextPassword;
    Button buttonLogin, buttonHome, buttonSignup;

    private final String CORRECT_EMAIL = "admin";
    private final String CORRECT_PASSWORD = "1234";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);
        buttonLogin = findViewById(R.id.buttonLogin);
        buttonHome = findViewById(R.id.buttonHome);
        buttonSignup = findViewById(R.id.buttonSignup);

        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = editTextEmail.getText().toString();
                String password = editTextPassword.getText().toString();

                if (email.equals(CORRECT_EMAIL) && password.equals(CORRECT_PASSWORD)) {
                    Toast.makeText(MainActivity.this, "Login successful!", Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(MainActivity.this, ProductActivity.class);
                    startActivity(intent);
                } else {
                    Toast.makeText(MainActivity.this, "Incorrect email or password!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        buttonHome.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Home button clicked!", Toast.LENGTH_SHORT).show()
        );

        buttonSignup.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Sign Up button clicked!", Toast.LENGTH_SHORT).show()
        );
    }
}