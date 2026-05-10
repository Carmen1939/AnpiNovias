package com.example.noviastore;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

public class BuyerHomeActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.buyer_home_activity);
        findViewById(R.id.btnCatalog).setOnClickListener(v -> open(CatalogActivity.class));
        findViewById(R.id.btnCart).setOnClickListener(v -> open(CartActivity.class));
        findViewById(R.id.btnBuyerProfile).setOnClickListener(v -> open(BuyerProfileActivity.class));
        findViewById(R.id.btnRoles).setOnClickListener(v -> open(RoleActivity.class));
    }

    private void open(Class<?> screen) {
        startActivity(new Intent(this, screen));
    }
}