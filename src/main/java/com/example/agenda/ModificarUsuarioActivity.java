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

public class ModificarUsuarioActivity extends AppCompatActivity {

    private EditText etCedula, etNombre, etApellido, etEmail, etTelefono;
    private RadioGroup rgSexo;
    private Button btnBuscar, btnGustos, btnPreferencias, btnGuardar, btnVolver;
    private TextView tvGustosResp, tvPrefResp;

    private ArrayList<ItemOpcion> gustosSeleccionados = new ArrayList<>();
    private ArrayList<ItemOpcion> prefSeleccionadas = new ArrayList<>();
    private Usuario usuarioEncontrado = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modificar_usuario);

        etCedula = findViewById(R.id.etCedulaModificar);
        btnBuscar = findViewById(R.id.btnBuscarModificar);
        
        etNombre = findViewById(R.id.etNombreMod);
        etApellido = findViewById(R.id.etApellidoMod);
        etEmail = findViewById(R.id.etEmailMod);
        etTelefono = findViewById(R.id.etTelefonoMod);
        rgSexo = findViewById(R.id.rgSexoMod);
        
        btnGustos = findViewById(R.id.btnGustosMod);
        btnPreferencias = findViewById(R.id.btnPreferenciasMod);
        tvGustosResp = findViewById(R.id.tvGustosRespMod);
        tvPrefResp = findViewById(R.id.tvPrefRespMod);
        
        btnGuardar = findViewById(R.id.btnGuardarMod);
        btnVolver = findViewById(R.id.btnVolverMod);


        setEdicionHabilitada(false);

        btnBuscar.setOnClickListener(v -> {
            String cedulaStr = etCedula.getText().toString();
            if (cedulaStr.isEmpty()) {
                Toast.makeText(this, "Ingrese una cédula", Toast.LENGTH_SHORT).show();
                return;
            }

            int cedulaBuscada = Integer.parseInt(cedulaStr);
            usuarioEncontrado = null;


            for (Usuario u : DataRepository.getListaUsuarios()) {
                if (u.getCedula() == cedulaBuscada) {
                    usuarioEncontrado = u;
                    break;
                }
            }

            if (usuarioEncontrado != null) {

                etNombre.setText(usuarioEncontrado.getNombre());
                etApellido.setText(usuarioEncontrado.getApellido());
                etEmail.setText(usuarioEncontrado.getEmail());
                etTelefono.setText(usuarioEncontrado.getTelefono());
                
                String sexo = usuarioEncontrado.getSexo();
                if (sexo.equals("Masculino")) {
                    ((RadioButton)findViewById(R.id.rbMasculinoMod)).setChecked(true);
                } else if (sexo.equals("Femenino")) {
                    ((RadioButton)findViewById(R.id.rbFemeninoMod)).setChecked(true);
                }
                

                gustosSeleccionados.clear();
                prefSeleccionadas.clear();
                tvGustosResp.setText("Toca para alterar");
                tvPrefResp.setText("Toca para alterar");

                setEdicionHabilitada(true);
                Toast.makeText(this, "Usuario encontrado", Toast.LENGTH_SHORT).show();
            } else {
                setEdicionHabilitada(false);
                Toast.makeText(this, "No existe un usuario con esa cédula", Toast.LENGTH_SHORT).show();
            }
        });

        ActivityResultLauncher<Intent> launcherGustos = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        gustosSeleccionados = (ArrayList<ItemOpcion>) result.getData().getSerializableExtra("listaGustos");
                        tvGustosResp.setText(gustosSeleccionados.size() + " a actualizar");
                    }
                });

        ActivityResultLauncher<Intent> launcherPref = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        prefSeleccionadas = (ArrayList<ItemOpcion>) result.getData().getSerializableExtra("listaPreferencias");
                        tvPrefResp.setText(prefSeleccionadas.size() + " a actualizar");
                    }
                });

        btnGustos.setOnClickListener(v -> launcherGustos.launch(new Intent(this, GustosActivity.class)));
        btnPreferencias.setOnClickListener(v -> launcherPref.launch(new Intent(this, PreferenciasActivity.class)));

        btnGuardar.setOnClickListener(v -> {
            if (usuarioEncontrado != null) {
                usuarioEncontrado.setNombre(etNombre.getText().toString());
                usuarioEncontrado.setApellido(etApellido.getText().toString());
                usuarioEncontrado.setEmail(etEmail.getText().toString());
                usuarioEncontrado.setTelefono(etTelefono.getText().toString());

                int selectedId = rgSexo.getCheckedRadioButtonId();
                if (selectedId != -1) {
                    RadioButton rb = findViewById(selectedId);
                    usuarioEncontrado.setSexo(rb.getText().toString());
                }

                if (!gustosSeleccionados.isEmpty() || !prefSeleccionadas.isEmpty()) {
                    ArrayList<ItemOpcion> nuevosHobbies = new ArrayList<>();
                    nuevosHobbies.addAll(gustosSeleccionados);
                    nuevosHobbies.addAll(prefSeleccionadas);
                    usuarioEncontrado.setHobbies(nuevosHobbies);
                }

                Toast.makeText(this, "Datos actualizados correctamente", Toast.LENGTH_SHORT).show();
                etCedula.setText("");
                setEdicionHabilitada(false);
            }
        });

        btnVolver.setOnClickListener(v -> finish());
    }

    private void setEdicionHabilitada(boolean habilitada) {
        findViewById(R.id.layoutEdicion).setVisibility(habilitada ? View.VISIBLE : View.GONE);
    }
}
