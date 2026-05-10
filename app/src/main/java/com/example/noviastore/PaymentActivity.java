package com.example.noviastore;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

public class PaymentActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.payment_activity);
        findViewById(R.id.btnHome).setOnClickListener(v -> open(BuyerHomeActivity.class));
    }

    private void open(Class<?> screen) {
        startActivity(new Intent(this, screen));
    }
}