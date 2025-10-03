package com.example.tsdmh7s21_rvij_p1p3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button btnsu, btnre, btnmul, btndi, btnra, btnN;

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
    }
    public void onClick(View v) {
        Intent intent = new Intent(this, activity_suma.class);
        startActivity(intent);
    }

    public void onClick2(View v) {
        Intent intent = new Intent(this, activity_resta.class);
        startActivity(intent);
    }

    public void onClick3(View v) {
        Intent intent = new Intent(this, activity_mul.class);
        startActivity(intent);
    }

    public void onClick4(View v) {
        Intent intent = new Intent(this, activity_division.class);
        startActivity(intent);
    }

    public void onClick5(View v) {
        Intent intent = new Intent(this, activity_potencia.class);
        startActivity(intent);


    }

    public void onClick7(View v) {
        Intent intent = new Intent(this, activity_raiz.class);
        startActivity(intent);


    }

}