package com.example.noviastore;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

public class CatalogActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.catalog_activity);
        findViewById(R.id.btnDetail).setOnClickListener(v -> open(ProductDetailActivity.class));
        findViewById(R.id.btnCart).setOnClickListener(v -> open(CartActivity.class));
        findViewById(R.id.btnHome).setOnClickListener(v -> open(BuyerHomeActivity.class));
    }

    private void open(Class<?> screen) {
        startActivity(new Intent(this, screen));
    }
}