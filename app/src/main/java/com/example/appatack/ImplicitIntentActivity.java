package com.example.appatack;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ImplicitIntentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_implicit_intent);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnHome = findViewById(R.id.btnHome);

        btnHome.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        });

        Intent intent = getIntent();
        if (intent != null && "io.hextree.attacksurface.ATTACK_ME".equals(intent.getAction())) {
            String dumpIntent = Utils.dumpIntent(this, intent);
            Log.i("Flag", dumpIntent);

            TextView text = findViewById(R.id.textIntent);
            text.setText(dumpIntent);

            if (getCallingActivity() != null) {
                Intent result = new Intent();
                result.putExtra("token", 1094795585);
                setResult(RESULT_OK, result);
                finish();
            }
        }

    }
}