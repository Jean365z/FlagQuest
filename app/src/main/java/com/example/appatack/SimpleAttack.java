package com.example.appatack;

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
    private SharedPreferences preferences;
    private static final String KEY_PACKAGE = "default_package";
    private static final String KEY_ACTIVITY = "default_activity";
    private static final String KEY_ACTION = "default_action";
    private static final String KEY_DATA = "default_data";
    private static final String DEFAULT_PACKAGE = "io.hextree.attacksurface";
    private static final String DEFAULT_ACTIVITY = "activities.Flag1Activity";
    private static final String DEFAULT_DATA = "https://app.hextree.io/map/android";
    private static final String DEFAULT_ACTION = "io.hextree.action.GIVE_FLAG";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_simple_attack);

        preferences = getSharedPreferences(
                getPackageName() + "_preferences",
                Context.MODE_PRIVATE
        );

        packageName = findViewById(R.id.packageName);
        activityName = findViewById(R.id.activityName);
        action = findViewById(R.id.action);
        dataUri = findViewById(R.id.dataUri);
        Button btnLaunch = findViewById(R.id.btnLaunch);
        Button btnResetDefaults = findViewById(R.id.btnResetDefaults);


        loadDefaults();

        btnLaunch.setOnClickListener(v -> launchIntent());
        btnResetDefaults.setOnClickListener(v -> loadDefaults());
    }

    private void loadDefaults() {
        // Carrega valores do SharedPreferences ou usa os padrões
        String packageVal = preferences.getString(SimpleAttack.KEY_PACKAGE, SimpleAttack.DEFAULT_PACKAGE);
        String activityVal = preferences.getString(SimpleAttack.KEY_ACTIVITY, SimpleAttack.DEFAULT_ACTIVITY);
        String actionVal = preferences.getString(SimpleAttack.KEY_ACTION, SimpleAttack.DEFAULT_ACTION);
        String dataVal = preferences.getString(SimpleAttack.KEY_DATA, SimpleAttack.DEFAULT_DATA);

        packageName.setText(packageVal);
        activityName.setText(activityVal);
        action.setText(actionVal);
        dataUri.setText(dataVal);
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
