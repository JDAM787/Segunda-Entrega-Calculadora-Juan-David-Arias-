package com.example.agenda;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ResultadoBusquedaActivity extends AppCompatActivity {

    private TextView tvCedula, tvNombre, tvApellido, tvEmail, tvTelefono, tvSexo, tvHobbies;
    private Button btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultado_busqueda);


        tvCedula = findViewById(R.id.tvCedulaResultado);
        tvNombre = findViewById(R.id.tvNombreResultado);
        tvApellido = findViewById(R.id.tvApellidoResultado);
        tvEmail = findViewById(R.id.tvEmailResultado);
        tvTelefono = findViewById(R.id.tvTelefonoResultado);
        tvSexo = findViewById(R.id.tvSexoResultado);
        tvHobbies = findViewById(R.id.tvHobbiesResultado);
        btnVolver = findViewById(R.id.btnVolver);


        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            tvCedula.setText(String.valueOf(extras.getInt("cedula")));
            tvNombre.setText(extras.getString("nombre"));
            tvApellido.setText(extras.getString("apellido"));
            tvEmail.setText(extras.getString("email"));
            tvTelefono.setText(extras.getString("telefono"));
            tvSexo.setText(extras.getString("sexo"));
            ArrayList<ItemOpcion> lista = (ArrayList<ItemOpcion>) extras.getSerializable("listaHobbies");
            if (lista != null && !lista.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                for (ItemOpcion item : lista) {
                    if (sb.length() > 0) sb.append(", ");
                    sb.append(item.getNombre());
                }
                tvHobbies.setText(sb.toString());
            } else {
                tvHobbies.setText("Ninguno");
            }
        }

        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
