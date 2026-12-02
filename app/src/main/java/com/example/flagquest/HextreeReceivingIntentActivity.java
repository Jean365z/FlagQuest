package com.example.flagquest;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class HextreeReceivingIntentActivity extends AppCompatActivity {

    String packageName = "io.hextree.attacksurface";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hextree_receiving_intent);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button btnCallFlag8 = findViewById(R.id.btnFlag8);
        btnCallFlag8.setOnClickListener(v -> callFlag8());

        Button btnCallFlag9 = findViewById(R.id.btnFlag9);
        btnCallFlag9.setOnClickListener(v -> callFlag9());
    }

    private void callFlag8(){
        String activityName = "activities.Flag8Activity";
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(packageName, packageName + "." + activityName));
        startActivityForResult(intent, 8);
    }

    private void callFlag9(){
        String activityName = "activities.Flag9Activity";
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(packageName, packageName + "." + activityName));
        startActivityForResult(intent, 9);
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent intent){
        super.onActivityResult(requestCode, resultCode, intent);
        Utils.showDialog(this, intent);
        Log.i("Flag", Utils.dumpIntent(this, intent));
    }
}