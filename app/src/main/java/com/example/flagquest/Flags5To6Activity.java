package com.example.flagquest;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Flags5To6Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_flags5_to6);

        Button btnFlag5 = findViewById(R.id.btnFlag5);
        btnFlag5.setOnClickListener(v -> {
            Flag5And6Helper.getFlag5(this, "back");
        });

        Button btnFlag6 = findViewById(R.id.btnFlag6);
        btnFlag6.setOnClickListener(v -> {
            Flag5And6Helper.getFlag5(this, "next");
        });
    }
}