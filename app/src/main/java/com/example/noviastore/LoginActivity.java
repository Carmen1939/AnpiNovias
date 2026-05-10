package com.example.noviastore;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;

public class LoginActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login_activity);

        findViewById(R.id.btnLogin).setOnClickListener(v -> startActivity(new Intent(this, RoleActivity.class)));

        findViewById(R.id.btnBiometric).setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Autenticación biométrica")
                    .setMessage("Biometría simulada correctamente para la entrega académica.")
                    .setPositiveButton("Continuar", (dialog, which) -> startActivity(new Intent(this, RoleActivity.class)))
                    .show();
        });

        findViewById(R.id.btnForgot).setOnClickListener(v -> startActivity(new Intent(this, ForgotPasswordActivity.class)));
    }
}