package com.example.noviastore;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

public class AdminProductsActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.admin_products_activity);
        findViewById(R.id.btnCreateDress).setOnClickListener(v -> open(CreateDressActivity.class));
        findViewById(R.id.btnEditDress).setOnClickListener(v -> open(EditDressActivity.class));
        findViewById(R.id.btnDeleteDress).setOnClickListener(v -> open(DeleteDressActivity.class));
        findViewById(R.id.btnAdminDashboard).setOnClickListener(v -> open(AdminDashboardActivity.class));
    }

    private void open(Class<?> screen) {
        startActivity(new Intent(this, screen));
    }
}