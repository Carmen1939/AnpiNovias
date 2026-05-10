package com.example.noviastore;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

public class RoleActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.role_activity);
        findViewById(R.id.btnBuyer).setOnClickListener(v -> open(BuyerHomeActivity.class));
        findViewById(R.id.btnSeller).setOnClickListener(v -> open(SellerPanelActivity.class));
        findViewById(R.id.btnAdmin).setOnClickListener(v -> open(AdminDashboardActivity.class));
    }

    private void open(Class<?> screen) {
        startActivity(new Intent(this, screen));
    }
}