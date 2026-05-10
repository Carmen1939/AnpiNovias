package com.example.noviastore;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

public class SellerPanelActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.seller_panel_activity);
        findViewById(R.id.btnSellerProducts).setOnClickListener(v -> open(SellerProductsActivity.class));
        findViewById(R.id.btnSellerOrders).setOnClickListener(v -> open(SellerOrdersActivity.class));
        findViewById(R.id.btnSellerProfile).setOnClickListener(v -> open(SellerProfileActivity.class));
        findViewById(R.id.btnRoles).setOnClickListener(v -> open(RoleActivity.class));
    }

    private void open(Class<?> screen) {
        startActivity(new Intent(this, screen));
    }
}