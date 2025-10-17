package com.example.lab1hf;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText szam1, szam2;
    TextView eredmeny;
    Button plusz, minusz, szorzas, osztas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        szam1 = findViewById(R.id.editTextSzam1);
        szam2 = findViewById(R.id.editTextSzam2);
        eredmeny = findViewById(R.id.textViewEredmeny);
        plusz = findViewById(R.id.buttonPlusz);
        minusz = findViewById(R.id.buttonMinusz);
        szorzas = findViewById(R.id.buttonSzorzas);
        osztas = findViewById(R.id.buttonOsztas);

        plusz.setOnClickListener(view -> szamolas("+"));
        minusz.setOnClickListener(view -> szamolas("-"));
        szorzas.setOnClickListener(view -> szamolas("*"));
        osztas.setOnClickListener(view -> szamolas("/"));
    }

    private void szamolas(String op) {
        try {
            double sz1 = Double.parseDouble(szam1.getText().toString());
            double sz2 = Double.parseDouble(szam2.getText().toString());
            double output = 0;

            switch (op) {
                case "+":
                    output = sz1 + sz2;
                    break;
                case "-":
                    output = sz1 - sz2;
                    break;
                case "*":
                    output = sz1 * sz2;
                    break;
                case "/":
                    if (sz2 == 0) {
                        eredmeny.setText("Hiba: Nullaval osztas!");
                        return;
                    }
                    output = sz1 / sz2;
                    break;
            }
            eredmeny.setText("Eredmeny: " + output);
        } catch (NumberFormatException e) {
            eredmeny.setText("Hiba: Adjal ervenyes szamokat!");
        }
    }

}