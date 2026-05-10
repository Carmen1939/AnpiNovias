package com.example.noviastore;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

public class CartActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.cart_activity);
        findViewById(R.id.btnPayment).setOnClickListener(v -> open(PaymentActivity.class));
        findViewById(R.id.btnCatalog).setOnClickListener(v -> open(CatalogActivity.class));
    }

    private void open(Class<?> screen) {
        startActivity(new Intent(this, screen));
    }
}