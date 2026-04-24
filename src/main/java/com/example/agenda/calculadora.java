package com.example.agenda;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class calculadora extends AppCompatActivity {
    private TextView THistorial, TResultado;
    private String cadena = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calculadora);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        THistorial = findViewById(R.id.THistorial);
        TResultado = findViewById(R.id.TResultado);


        findViewById(R.id.btnHistorial).setOnClickListener(v -> mostrarHistorial());
    }

    public void volverAMain(View v) {
        finish();
    }

    private void mostrarHistorial() {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        View view = getLayoutInflater().inflate(R.layout.layout_historial_bottom_sheet, null);

        RecyclerView rv = view.findViewById(R.id.rvHistorial);
        TextView tvVacio = view.findViewById(R.id.tvVacio);

        if (DataRepository.getListaHistorialCalculadora().isEmpty()) {
            tvVacio.setVisibility(View.VISIBLE);
            rv.setVisibility(View.GONE);
        } else {
            tvVacio.setVisibility(View.GONE);
            rv.setVisibility(View.VISIBLE);
            rv.setLayoutManager(new LinearLayoutManager(this));
            HistorialAdapter adapter = new HistorialAdapter(DataRepository.getListaHistorialCalculadora(), entry -> {

                cadena = entry.getResultado().replace("= ", "").replace(",", ".");
                visualizar();
                bottomSheetDialog.dismiss();
            });
            rv.setAdapter(adapter);
        }

        bottomSheetDialog.setContentView(view);
        bottomSheetDialog.show();
    }

    private void añadirNumero(String numero) {
        if (cadena.endsWith("/100")) {
            cadena += "*";
        }
        cadena += numero;
        visualizar();
    }

    public void borrar(View v){
        int l = cadena.length();
        if (l > 0) {
            if (cadena.endsWith("/100")) {
                cadena = cadena.substring(0, l - 4);
            } else {
                cadena = cadena.substring(0, l - 1);
            }
            visualizar();
        }
    }

    public void punto(View v){
        if (!cadena.endsWith(".")) {
            cadena = cadena + ".";
            visualizar();
        }
    }

    public void t7(View v) { añadirNumero("7"); }
    public void t8(View v) { añadirNumero("8"); }
    public void t9(View v) { añadirNumero("9"); }
    public void t4(View v) { añadirNumero("4"); }
    public void t5(View v) { añadirNumero("5"); }
    public void t6(View v) { añadirNumero("6"); }
    public void t1(View v) { añadirNumero("1"); }
    public void t2(View v) { añadirNumero("2"); }
    public void t3(View v) { añadirNumero("3"); }
    public void t0(View v) { añadirNumero("0"); }

    public void sumar(View v) { cadena = cadena + "+"; visualizar(); }
    public void restar(View v) { cadena = cadena + "-"; visualizar(); }
    public void multiplicar(View v) { cadena = cadena + "*"; visualizar(); }
    public void dividir(View v) { cadena = cadena + "/"; visualizar(); }

    public void porcentaje(View v) {
        if (!cadena.isEmpty() && !cadena.endsWith("/100")) {
            cadena = cadena + "/100";
            visualizar();
        }
    }

    public void limpiar(View v) {
        cadena = "";
        TResultado.setText("0");
        visualizar();
    }

    public void igual(View v) {
        try {
            if (cadena.isEmpty()) return;
            Expression e = new ExpressionBuilder(cadena).build();
            double res = e.evaluate();
            DecimalFormat df = new DecimalFormat("#.#######");
            String resultadoFormateado = "= " + df.format(res);


            DataRepository.agregarHistorialCalculadora(new HistorialEntry(THistorial.getText().toString(), resultadoFormateado));
            DataRepository.guardarDatos(this);

            TResultado.setText(resultadoFormateado);
        } catch (Exception ex) {
            TResultado.setText("Error");
        }
    }

    public void visualizar() {
        String visual = cadena.replace("/100*", "%")
                .replace("/100", "%")
                .replace("*", "x")
                .replace("/", "÷");
        THistorial.setText(visual);
    }
}
