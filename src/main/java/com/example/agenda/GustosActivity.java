package com.example.agenda;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class GustosActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gustos);

        CheckBox cbLeer = findViewById(R.id.cbLeer);
        CheckBox cbViajar = findViewById(R.id.cbViajar);
        CheckBox cbCocinar = findViewById(R.id.cbCocinar);
        CheckBox cbBailar = findViewById(R.id.cbBailar);
        CheckBox cbProgramar = findViewById(R.id.cbProgramar);
        Button btnGuardar = findViewById(R.id.btnGuardarGustos);

        btnGuardar.setOnClickListener(v -> {
            ArrayList<ItemOpcion> seleccionados = new ArrayList<>();
            if (cbLeer.isChecked()) seleccionados.add(new ItemOpcion("Leer"));
            if (cbViajar.isChecked()) seleccionados.add(new ItemOpcion("Viajar"));
            if (cbCocinar.isChecked()) seleccionados.add(new ItemOpcion("Cocinar"));
            if (cbBailar.isChecked()) seleccionados.add(new ItemOpcion("Bailar"));
            if (cbProgramar.isChecked()) seleccionados.add(new ItemOpcion("Programar"));

            Intent resultIntent = new Intent();
            resultIntent.putExtra("listaGustos", seleccionados);
            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }
}
