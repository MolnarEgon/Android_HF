package com.example.lab3hf;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ProductActivity extends AppCompatActivity {

    EditText editName, editPrice;
    TextView textProducts;
    Button buttonAdd, buttonCancel, buttonShow;

    ArrayList<Product> productList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product);

        editName = findViewById(R.id.editTextName);
        editPrice = findViewById(R.id.editTextPrice);
        textProducts = findViewById(R.id.textViewProducts);
        buttonAdd = findViewById(R.id.buttonAdd);
        buttonCancel = findViewById(R.id.buttonCancel);
        buttonShow = findViewById(R.id.buttonShow);

        buttonAdd.setOnClickListener(v -> {
            String name = editName.getText().toString();
            String priceText = editPrice.getText().toString();

            if (name.isEmpty() || priceText.isEmpty()) {
                Toast.makeText(ProductActivity.this, "Fill all the fields!", Toast.LENGTH_SHORT).show();
                return;
            }

            double price = Double.parseDouble(priceText);
            Product product = new Product(name, price);
            productList.add(product);

            Toast.makeText(ProductActivity.this, "Product added!", Toast.LENGTH_SHORT).show();
        });

        buttonCancel.setOnClickListener(v -> {
            editName.setText("");
            editPrice.setText("");
        });

        buttonShow.setOnClickListener(v -> {
            StringBuilder builder = new StringBuilder();
            for (Product p : productList) {
                builder.append(p.toString()).append("\n");
            }
            textProducts.setText(builder.toString());
        });
    }
}