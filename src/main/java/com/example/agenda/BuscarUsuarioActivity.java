package com.example.agenda;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class BuscarUsuarioActivity extends AppCompatActivity {

    private EditText etCedula, etNombre, etApellido, etEmail, etTelefono;
    private RadioGroup rgSexo;
    private Button btnGustos, btnPreferencias, btnAnadir, btnVolver;
    private TextView tvGustosResp, tvPrefResp;

    private ArrayList<ItemOpcion> gustosSeleccionados = new ArrayList<>();
    private ArrayList<ItemOpcion> prefSeleccionadas = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_buscar_usuario);


        etCedula = findViewById(R.id.etCedulaIngreso);
        etNombre = findViewById(R.id.etNombreIngreso);
        etApellido = findViewById(R.id.etApellidoIngreso);
        etEmail = findViewById(R.id.etEmailIngreso);
        etTelefono = findViewById(R.id.etTelefonoIngreso);
        rgSexo = findViewById(R.id.rgSexo);
        
        btnGustos = findViewById(R.id.btnGustos);
        btnPreferencias = findViewById(R.id.btnPreferencias);
        tvGustosResp = findViewById(R.id.tvGustosResp);
        tvPrefResp = findViewById(R.id.tvPrefResp);
        
        btnAnadir = findViewById(R.id.btnAnadir);
        btnVolver = findViewById(R.id.btnVolverAtras);

        ActivityResultLauncher<Intent> launcherGustos = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        gustosSeleccionados = (ArrayList<ItemOpcion>) result.getData().getSerializableExtra("listaGustos");
                        tvGustosResp.setText(gustosSeleccionados.size() + " seleccionados");
                    }
                });

        ActivityResultLauncher<Intent> launcherPref = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        prefSeleccionadas = (ArrayList<ItemOpcion>) result.getData().getSerializableExtra("listaPreferencias");
                        tvPrefResp.setText(prefSeleccionadas.size() + " seleccionadas");
                    }
                });

        btnGustos.setOnClickListener(v -> launcherGustos.launch(new Intent(BuscarUsuarioActivity.this, GustosActivity.class)));
        btnPreferencias.setOnClickListener(v -> launcherPref.launch(new Intent(BuscarUsuarioActivity.this, PreferenciasActivity.class)));

        btnAnadir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String cedulaStr = etCedula.getText().toString();
                String nombre = etNombre.getText().toString();
                String apellido = etApellido.getText().toString();
                String email = etEmail.getText().toString();
                String telefono = etTelefono.getText().toString();

                int selectedId = rgSexo.getCheckedRadioButtonId();
                String sexo = "";
                if (selectedId != -1) {
                    RadioButton rb = findViewById(selectedId);
                    sexo = rb.getText().toString();
                }

                ArrayList<ItemOpcion> hobbiesFinales = new ArrayList<>();
                hobbiesFinales.addAll(gustosSeleccionados);
                hobbiesFinales.addAll(prefSeleccionadas);

                if (!cedulaStr.isEmpty() && !nombre.isEmpty() && !apellido.isEmpty()) {
                    int cedula = Integer.parseInt(cedulaStr);
                    
                    Usuario nuevoUsuario = new Usuario(nombre, apellido, cedula, email, telefono, sexo, hobbiesFinales);
                    DataRepository.agregarUsuario(nuevoUsuario);
                    DataRepository.guardarDatos(BuscarUsuarioActivity.this);
                    
                    Toast.makeText(BuscarUsuarioActivity.this, "Usuario añadido correctamente", Toast.LENGTH_SHORT).show();
                    limpiarCampos();
                } else {
                    Toast.makeText(BuscarUsuarioActivity.this, "Por favor, llene los campos principales", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnVolver.setOnClickListener(v -> finish());
    }

    private void limpiarCampos() {
        etCedula.setText("");
        etNombre.setText("");
        etApellido.setText("");
        etEmail.setText("");
        etTelefono.setText("");
        rgSexo.clearCheck();
        
        gustosSeleccionados.clear();
        prefSeleccionadas.clear();
        tvGustosResp.setText("Ninguno");
        tvPrefResp.setText("Ninguno");
    }
}
