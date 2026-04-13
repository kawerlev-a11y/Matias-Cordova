package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText numeroCordova, baseCordova;
    Button btnConvertir;
    TextView resultadoCordova;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        numeroCordova = findViewById(R.id.numeroCordova);
        baseCordova = findViewById(R.id.baseCordova);
        btnConvertir = findViewById(R.id.btnConvertir);
        resultadoCordova = findViewById(R.id.resultadoCordova);

        btnConvertir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                convertir();
            }
        });
    }

    private void convertir() {
        String numero = numeroCordova.getText().toString().trim();
        String baseTexto = baseCordova.getText().toString().trim();

        if (numero.isEmpty() || baseTexto.isEmpty()) {
            resultadoCordova.setText("Resultado: campos vacíos");
            Toast.makeText(this, "Campos vacíos", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int base = Integer.parseInt(baseTexto);
            if (base < 2 || base > 9) {
                resultadoCordova.setText("Resultado: base inválida");
                Toast.makeText(this, "La base debe ser de 2 a 9", Toast.LENGTH_SHORT).show();
                return;
            }
            int decimal = Integer.parseInt(numero, base);
            resultadoCordova.setText("Resultado en base 10: " + decimal);
            Toast.makeText(this, "Conversión exitosa", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            resultadoCordova.setText("Resultado: entrada inválida");
            Toast.makeText(this, "Número inválido para esa base", Toast.LENGTH_SHORT).show();
        }
    }
}