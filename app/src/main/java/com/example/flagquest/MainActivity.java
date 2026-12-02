package com.example.flagquest;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button btnFlag1 = findViewById(R.id.btnSimpleAttack);

        btnFlag1.setOnClickListener(v -> {
                    Intent intent = new Intent(MainActivity.this, SimpleAttack.class);
                    startActivity(intent);
                });

        Button btnFlag4 = findViewById(R.id.btnFlag4);

        btnFlag4.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Flag4Activity.class);
            startActivity(intent);
        });

        Button btnFlag5 = findViewById(R.id.btnFlag5);

        btnFlag5.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Flags5To6Activity.class);
            startActivity(intent);
        });

        Button btnFlag7 = findViewById(R.id.btnFlag7);

        btnFlag7.setOnClickListener(v -> {
            LifeCycleFlag7Helper.LaunchItent(this);
        });

        Button btnReceiveIntents = findViewById(R.id.btnReceiveIntents);

        btnReceiveIntents.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, HextreeReceivingIntentActivity.class);
            startActivity(intent);
        });

        Button btnCam = findViewById(R.id.btnCamTest);

        btnCam.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CamTestActivity.class);
            startActivity(intent);
        });

        Button btnFlag12 = findViewById(R.id.btnFlag12);
        btnFlag12.setOnClickListener(v -> {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(
                    "io.hextree.attacksurface",
                    "io.hextree.attacksurface.activities.Flag12Activity"));
            intent.putExtra("LOGIN", true);
            startActivity(intent);
        });

        Button btnFlag22 = findViewById(R.id.btnFlag22);
        btnFlag22.setOnClickListener(v -> {
            Intent pendingTarget = new Intent(MainActivity.this, ImplicitIntentActivity.class);
            PendingIntent pendingIntent = PendingIntent.getActivity(MainActivity.this, 0, pendingTarget, PendingIntent.FLAG_MUTABLE);
            Intent atackIntent = new Intent();
            atackIntent.setComponent(new ComponentName(
                    "io.hextree.attacksurface",
                    "io.hextree.attacksurface.activities.Flag22Activity"));
            atackIntent.putExtra("PENDING", pendingIntent);
            startActivity(atackIntent);
        });

        Button btnDeeplink = findViewById(R.id.btnDeeplinkBuilder);
        btnDeeplink.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, DeeplinkBuilderActivity.class)));


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}