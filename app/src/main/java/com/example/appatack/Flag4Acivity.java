package com.example.appatack;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Flag4Acivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_flag4_acivity);
        Button btnPrepare = findViewById(R.id.btnPrepare);
        Button btnBuild = findViewById(R.id.btnBuild);
        Button btnGet = findViewById(R.id.btnGet);
        Button btnFinish = findViewById(R.id.btnFinish);

        btnPrepare.setOnClickListener(v -> {
            LaunchItent("PREPARE_ACTION");
        });
        btnBuild.setOnClickListener(v -> {
            LaunchItent("BUILD_ACTION");
        });
        btnGet.setOnClickListener(v -> {
            LaunchItent("GET_FLAG_ACTION");
        });
        btnFinish.setOnClickListener(v -> {
            LaunchItent("");
        });
   }
   private void LaunchItent(String action){
       String packageName = "io.hextree.attacksurface";
       String activityName = "activities.Flag4Activity";
       Intent intent = new Intent();
       intent.setComponent(new ComponentName(packageName, packageName + "." + activityName));
       intent.setData(Uri.parse("https://app.hextree.io/map/android"));
       intent.setAction(action);
       startActivity(intent);
   }
}
