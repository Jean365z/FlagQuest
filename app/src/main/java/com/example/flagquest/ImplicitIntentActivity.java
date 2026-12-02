package com.example.flagquest;

import static com.example.flagquest.Utils.dumpIntent;

import android.app.PendingIntent;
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
            String dumpIntent = dumpIntent(this, intent);
            Log.i("Flag", dumpIntent);

            TextView text = findViewById(R.id.textIntent);
            text.setText(dumpIntent);

            if (getCallingActivity() != null) {
                Intent result = new Intent();
                result.putExtra("token", 1094795585);
                setResult(RESULT_OK, result);
                finish();
            }
        } else if (intent != null && "io.hextree.attacksurface.MUTATE_ME".equals(intent.getAction())) {
            PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("pending_intent");
            if (pendingIntent != null) {
                String dumpPendigIntent = dumpIntent(this, intent);
                Log.i("Teste", dumpPendigIntent);
                TextView text = findViewById(R.id.textIntent);
                text.setText(dumpPendigIntent);
                try {
                    Intent mutatedIntent = new Intent();
                    mutatedIntent.putExtra("code", 42);
                    pendingIntent.send(this, 0, mutatedIntent);
                } catch (Exception e){
                    e.printStackTrace();
                }
            }
        } else if (intent != null) {
            String dumpIntent = dumpIntent(this, intent);
            Log.i("Flag", dumpIntent);
            TextView text = findViewById(R.id.textIntent);
            text.setText(dumpIntent);
        }

    }
}