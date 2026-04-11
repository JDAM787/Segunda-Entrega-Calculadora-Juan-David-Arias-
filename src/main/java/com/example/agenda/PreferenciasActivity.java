package com.example.agenda;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class PreferenciasActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_preferencias);

        CheckBox cbAndroid = findViewById(R.id.cbAndroid);
        CheckBox cbIOS = findViewById(R.id.cbIOS);
        CheckBox cbWeb = findViewById(R.id.cbWeb);
        CheckBox cbBackend = findViewById(R.id.cbBackend);
        CheckBox cbIA = findViewById(R.id.cbIA);
        Button btnGuardar = findViewById(R.id.btnGuardarPreferencias);

        btnGuardar.setOnClickListener(v -> {
            ArrayList<ItemOpcion> seleccionados = new ArrayList<>();
            if (cbAndroid.isChecked()) seleccionados.add(new ItemOpcion("Android"));
            if (cbIOS.isChecked()) seleccionados.add(new ItemOpcion("iOS"));
            if (cbWeb.isChecked()) seleccionados.add(new ItemOpcion("Desarrollo Web"));
            if (cbBackend.isChecked()) seleccionados.add(new ItemOpcion("Backend"));
            if (cbIA.isChecked()) seleccionados.add(new ItemOpcion("Inteligencia Artificial"));

            Intent resultIntent = new Intent();
            resultIntent.putExtra("listaPreferencias", seleccionados);
            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }
}
