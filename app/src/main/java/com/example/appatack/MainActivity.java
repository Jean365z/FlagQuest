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

import java.net.URI;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button btnFlag1 = findViewById(R.id.btnFlag1);

        btnFlag1.setOnClickListener(v -> {
                    Intent intent = new Intent();

                    intent.setComponent(new ComponentName(
                            "io.hextree.attacksurface",
                            "io.hextree.attacksurface.activities.Flag1Activity"
                    ));

                    startActivity(intent);

                });

        Button btnFlag2 = findViewById(R.id.btnFlag2);

        btnFlag2.setOnClickListener(v -> {
            Intent intent = new Intent();

            intent.setComponent(new ComponentName(
                    "io.hextree.attacksurface",
                    "io.hextree.attacksurface.activities.Flag2Activity"
            ));

            intent.setAction("io.hextree.action.GIVE_FLAG");

            startActivity(intent);

        });

        Button btnFlag3 = findViewById(R.id.btnFlag3);

        btnFlag3.setOnClickListener(v -> {
            Intent intent = new Intent();

            intent.setComponent(new ComponentName(
                    "io.hextree.attacksurface",
                    "io.hextree.attacksurface.activities.Flag3Activity"
            ));

            intent.setAction("io.hextree.action.GIVE_FLAG");
            Uri data = Uri.parse("https://app.hextree.io/map/android");

            intent.setData(data);

            startActivity(intent);

        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}