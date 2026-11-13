package com.example.appatack;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class LifeCycleFlag7 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_life_cycle_flag7);
        Button btnOpen = findViewById(R.id.btnOpen);
        Button btnReOpen = findViewById(R.id.btnReOpen);

        btnOpen.setOnClickListener(v -> {
            LaunchItent();
        });

    }
    private void LaunchItent(){
        String packageName = "io.hextree.attacksurface";
        String activityName = "activities.Flag7Activity";
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(packageName, packageName + "." + activityName));
        intent.setData(Uri.parse("https://app.hextree.io/map/android"));
        intent.setAction("OPEN");
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);

        new Handler().postDelayed((Runnable) () -> {
            Intent intent2 = new Intent();
            intent2.setComponent(new ComponentName(packageName, packageName + "." + activityName));
            intent2.setData(Uri.parse("https://app.hextree.io/map/android"));
            intent2.setAction("REOPEN");
            intent2.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent2);
            }, 1000);
    }
}
