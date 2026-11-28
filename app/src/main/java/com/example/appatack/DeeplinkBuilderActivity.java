package com.example.appatack;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class DeeplinkBuilderActivity extends AppCompatActivity {

    private EditText edtLink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deeplink_builder);

        edtLink = findViewById(R.id.edtLink);
        edtLink.setText("hex://flag?action=give-me");

        Button btnOpen = findViewById(R.id.btnOpenDeeplink);
        btnOpen.setOnClickListener(v -> abrirDeeplink());
    }

    private void abrirDeeplink() {
        String link = edtLink.getText().toString().trim();

        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(link));
        intent.addCategory(Intent.CATEGORY_DEFAULT);
        intent.addCategory(Intent.CATEGORY_BROWSABLE);

        // O flag13 exige que esse extra exista; qualquer valor não nulo serve.
        intent.putExtra("com.android.browser.application_id", getPackageName());

        // Para este desafio, força o destino. Para um builder genérico,
        // remova esta linha e deixe o sistema resolver pelo filtro.
        intent.setComponent(new ComponentName(
                "io.hextree.attacksurface",
                "io.hextree.attacksurface.activities.Flag13Activity"));

        startActivity(intent);
    }
}