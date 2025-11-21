package com.example.lab4hf;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

import java.util.List;

public class CurrencyAdapter extends ArrayAdapter<Currency> {

    public CurrencyAdapter(Context ctx, List<Currency> list) {
        super(ctx, 0, list);
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.list_item_currency, parent, false);
        }

        Currency c = getItem(position);

        ((ImageView) convertView.findViewById(R.id.imgFlag)).setImageResource(c.flagRes);
        ((TextView) convertView.findViewById(R.id.txtCurrency)).setText(c.code);
        ((TextView) convertView.findViewById(R.id.txtFullName)).setText(c.fullName);
        ((TextView) convertView.findViewById(R.id.txtBuyPrice)).setText(c.buy);
        ((TextView) convertView.findViewById(R.id.txtSellPrice)).setText(c.sell);

        return convertView;
    }
}
