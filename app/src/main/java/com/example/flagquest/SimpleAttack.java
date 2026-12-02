package com.example.flagquest;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SimpleAttack extends AppCompatActivity {

    private EditText packageName, activityName, action, dataUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_simple_attack);

        packageName = findViewById(R.id.packageName);
        activityName = findViewById(R.id.activityName);
        action = findViewById(R.id.action);
        dataUri = findViewById(R.id.dataUri);
        Button btnLaunch = findViewById(R.id.btnLaunch);

        packageName.setText("io.hextree.attacksurface");
        activityName.setText("activities.Flag1Activity");
        action.setText("io.hextree.action.GIVE_FLAG");
        dataUri.setText("https://app.hextree.io/map/android");

        btnLaunch.setOnClickListener(v -> launchIntent());
    }


    private void launchIntent() {
            String packageName = this.packageName.getText().toString();
            String activityName = this.activityName.getText().toString();
            String action = this.action.getText().toString();
            String dataUri = this.dataUri.getText().toString();

            if (packageName.isEmpty() || activityName.isEmpty()) {
                Toast.makeText(this, "Pacote e Activity são obrigatórios!", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent();

            intent.setComponent(new ComponentName(packageName, packageName + "." + activityName));

            if (!action.isEmpty()) {
                intent.setAction(action);
            }

            if (!dataUri.isEmpty()) {
                intent.setData(Uri.parse(dataUri));
            }

        try {
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Ocorreu um erro ao executar. Verifique os dados e tente novamente.", Toast.LENGTH_LONG).show();
        }


    }

}
