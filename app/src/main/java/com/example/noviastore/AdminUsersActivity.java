package com.example.noviastore;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

public class AdminUsersActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.admin_users_activity);
        findViewById(R.id.btnCreateUser).setOnClickListener(v -> open(CreateUserActivity.class));
        findViewById(R.id.btnEditUser).setOnClickListener(v -> open(EditUserActivity.class));
        findViewById(R.id.btnDeleteUser).setOnClickListener(v -> open(DeleteUserActivity.class));
        findViewById(R.id.btnAdminDashboard).setOnClickListener(v -> open(AdminDashboardActivity.class));
    }

    private void open(Class<?> screen) {
        startActivity(new Intent(this, screen));
    }
}