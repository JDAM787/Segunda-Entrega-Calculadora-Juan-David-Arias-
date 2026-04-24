package com.example.agenda;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.ArrayList;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        // Cargar los datos desde los archivos al iniciar
        DataRepository.cargarDatos(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText etUser = findViewById(R.id.etLoginUsuario);
        EditText etPass = findViewById(R.id.etLoginContrasena);
        Button btnIngresar = findViewById(R.id.btnIngresar);
        Button btnVolver = findViewById(R.id.btnVolverLogin);

        btnIngresar.setOnClickListener(v -> {
            String user = etUser.getText().toString().trim();
            String pass = etPass.getText().toString().trim();

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Llene ambos campos", Toast.LENGTH_SHORT).show();
                return;
            }

            if ("admin".equals(user) && "admin".equals(pass)) {
                ingresar(user);
                return;
            }

            ArrayList<Credencial> credenciales = DataRepository.getListaCredenciales();
            boolean valido = false;

            for (Credencial c : credenciales) {
                if (c.getUsuario().equals(user) && c.getContrasena().equals(pass)) {
                    valido = true;
                    break;
                }
            }

            if (valido) {
                ingresar(user);
            } else {
                Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
            }
        });

        btnVolver.setOnClickListener(v -> finish());
    }

    private void ingresar(String user) {
        Toast.makeText(this, "Bienvenido " + user, Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
