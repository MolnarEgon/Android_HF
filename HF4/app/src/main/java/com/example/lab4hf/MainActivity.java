package com.example.lab4hf;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView list;
    ArrayList<Currency> data;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        list = findViewById(R.id.currencyList);
        data = new ArrayList<>();

        data.add(new Currency("EUR", "Euro", "4,4100 RON", "4,5500 RON", R.drawable.flag_eur));
        data.add(new Currency("USD", "Dolar american", "3,9750 RON", "4,1450 RON", R.drawable.flag_usa));
        data.add(new Currency("GBP", "Lira sterlină", "6,1250 RON", "6,3550 RON", R.drawable.flag_gbp));
        data.add(new Currency("AUD", "Dolar australian", "2,9600 RON", "3,0600 RON", R.drawable.flag_aud));
        data.add(new Currency("CAD", "Dolar canadian", "3,0950 RON", "3,2650 RON", R.drawable.flag_cad));
        data.add(new Currency("CHF", "Franc elvețian", "4,2300 RON", "4,3300 RON", R.drawable.flag_chf));
        data.add(new Currency("DKK", "Coroană daneză", "0,5850 RON", "0,6150 RON", R.drawable.flag_dkk));
        data.add(new Currency("HUF", "Forint maghiar", "0,0136 RON", "0,0146 RON", R.drawable.flag_huf));

        CurrencyAdapter adapter = new CurrencyAdapter(this, data);
        list.setAdapter(adapter);

        list.setOnItemClickListener((parent, view, pos, id) -> {
            Currency c = data.get(pos);
            Toast.makeText(
                    this,
                    c.code + " → Cumpără: " + c.buy,
                    Toast.LENGTH_LONG
            ).show();
        });
    }
}
