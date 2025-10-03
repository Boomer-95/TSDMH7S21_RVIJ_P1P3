package com.example.tsdmh7s21_rvij_p1p3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.activity.EdgeToEdge;

public class activity_raiz extends AppCompatActivity {

    EditText r1, r2;
    Button btnraiz;
    TextView lbresultadoraiz;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_raiz);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        r1 = findViewById(R.id.r1); // valor base
        r2 = findViewById(R.id.r2); // índice de raíz
        btnraiz = findViewById(R.id.btnraiz);
        lbresultadoraiz = findViewById(R.id.lbresultadoraiz);
    }

    public void onclickraiz(View view) {
        try {
            double a = Double.parseDouble(r1.getText().toString());
            double b = Double.parseDouble(r2.getText().toString());

            if (b == 0) {
                lbresultadoraiz.setText("No se puede calcular raíz con índice 0");
                return;
            }

            double resultado = Math.pow(a, 1.0 / b);
            String cadena = String.format("La raíz %s de %.2f es: %.4f", b, a, resultado);
            lbresultadoraiz.setText(cadena);

        } catch (NumberFormatException e) {
            lbresultadoraiz.setText("Por favor ingresa ambos valores correctamente");
        }
    }
}