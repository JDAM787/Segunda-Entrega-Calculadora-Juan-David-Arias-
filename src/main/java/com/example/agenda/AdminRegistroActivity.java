package com.example.agenda;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AdminRegistroActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_registro);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText etUsuario = findViewById(R.id.etNuevoUsuario);
        EditText etContrasena = findViewById(R.id.etNuevaContrasena);
        Button btnRegistrar = findViewById(R.id.btnRegistrarUsuario);
        Button btnVolver = findViewById(R.id.btnVolverAdmin);

        btnRegistrar.setOnClickListener(v -> {
            String user = etUsuario.getText().toString().trim();
            String pass = etContrasena.getText().toString().trim();

            if (!user.isEmpty() && !pass.isEmpty()) {
                // Guardar en memoria
                DataRepository.agregarCredencial(new Credencial(user, pass));
                
                // Guardar en archivo (persistencia)
                try {
                    java.io.OutputStreamWriter osw = new java.io.OutputStreamWriter(openFileOutput(user, android.content.Context.MODE_PRIVATE));
                    osw.write(pass);
                    osw.flush();
                    osw.close();
                } catch (Exception e) {
                    Toast.makeText(this, "Error al guardar el archivo", Toast.LENGTH_SHORT).show();
                }

                Toast.makeText(this, "Usuario registrado exitosamente", Toast.LENGTH_SHORT).show();
                etUsuario.setText("");
                etContrasena.setText("");
            } else {
                Toast.makeText(this, "Debe llenar ambos campos", Toast.LENGTH_SHORT).show();
            }
        });

        btnVolver.setOnClickListener(v -> finish());
    }
}
