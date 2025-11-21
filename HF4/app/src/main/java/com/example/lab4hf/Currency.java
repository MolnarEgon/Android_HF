package com.example.lab4hf;

public class Currency {
    String code;
    String fullName;
    String buy;
    String sell;
    int flagRes;

    public Currency(String code, String fullName, String buy, String sell, int flagRes) {
        this.code = code;
        this.fullName = fullName;
        this.buy = buy;
        this.sell = sell;
        this.flagRes = flagRes;
    }
}
