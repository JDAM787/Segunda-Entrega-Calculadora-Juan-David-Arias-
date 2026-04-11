package com.example.agenda;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class InicioActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_inicio);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnAdmin = findViewById(R.id.btnAdmin);
        Button btnUsuario = findViewById(R.id.btnUsuario);

        btnAdmin.setOnClickListener(v -> {
            startActivity(new Intent(InicioActivity.this, AdminRegistroActivity.class));
        });

        btnUsuario.setOnClickListener(v -> {
            startActivity(new Intent(InicioActivity.this, LoginActivity.class));
        });
    }
}
