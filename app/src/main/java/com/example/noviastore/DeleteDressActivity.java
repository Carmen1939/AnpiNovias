package com.example.noviastore;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

public class DeleteDressActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.delete_dress_activity);

        findViewById(R.id.btnAction).setOnClickListener(v ->
                Toast.makeText(this, "Vestido eliminado correctamente", Toast.LENGTH_LONG).show()
        );

        findViewById(R.id.btnBack).setOnClickListener(v ->
                startActivity(new Intent(this, SellerProductsActivity.class))
        );
    }
}