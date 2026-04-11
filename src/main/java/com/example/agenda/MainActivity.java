package com.example.agenda;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText etCedulaBusqueda;
    private Button btnBuscar, btnNuevaVentana, btnCalculadora, btnCerrarSesion, btnModificarMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etCedulaBusqueda = findViewById(R.id.etCedulaBusqueda);
        btnBuscar = findViewById(R.id.btnBuscar);
        btnNuevaVentana = findViewById(R.id.btnNuevaVentana);
        btnCalculadora = findViewById(R.id.btnCalculadora);
        btnCerrarSesion = findViewById(R.id.btnCerrarSesion);
        btnModificarMain = findViewById(R.id.btnModificarMain);

        btnBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String cedulaStr = etCedulaBusqueda.getText().toString();

                if (!cedulaStr.isEmpty()) {
                    int cedulaBuscada = Integer.parseInt(cedulaStr);
                    ArrayList<Usuario> lista = DataRepository.getListaUsuarios();

                    Usuario usuarioEncontrado = lista.stream()
                            .filter(u -> u.getCedula() == cedulaBuscada)
                            .findFirst()
                            .orElse(null);

                    if (usuarioEncontrado != null) {
                        Intent intent = new Intent(MainActivity.this, ResultadoBusquedaActivity.class);
                        intent.putExtra("nombre", usuarioEncontrado.getNombre());
                        intent.putExtra("apellido", usuarioEncontrado.getApellido());
                        intent.putExtra("cedula", usuarioEncontrado.getCedula());
                        intent.putExtra("email", usuarioEncontrado.getEmail());
                        intent.putExtra("telefono", usuarioEncontrado.getTelefono());
                        intent.putExtra("sexo", usuarioEncontrado.getSexo());
                        intent.putExtra("listaHobbies", usuarioEncontrado.getHobbies());
                        startActivity(intent);
                    } else {
                        Toast.makeText(MainActivity.this, "Usuario no encontrado", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(MainActivity.this, "Ingrese una cédula para buscar", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnNuevaVentana.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, BuscarUsuarioActivity.class);
                startActivity(intent);
            }
        });

        btnCalculadora.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, calculadora.class);
                startActivity(intent);
            }
        });

        btnModificarMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, ModificarUsuarioActivity.class));
            }
        });

        btnCerrarSesion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, LoginActivity.class);

                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }
}
