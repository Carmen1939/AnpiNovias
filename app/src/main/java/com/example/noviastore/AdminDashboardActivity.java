package com.example.noviastore;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

public class AdminDashboardActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.admin_dashboard_activity);
        findViewById(R.id.btnUsers).setOnClickListener(v -> open(AdminUsersActivity.class));
        findViewById(R.id.btnProducts).setOnClickListener(v -> open(AdminProductsActivity.class));
        findViewById(R.id.btnSales).setOnClickListener(v -> open(AdminSalesReportActivity.class));
        findViewById(R.id.btnRoles).setOnClickListener(v -> open(RoleActivity.class));
    }

    private void open(Class<?> screen) {
        startActivity(new Intent(this, screen));
    }
}