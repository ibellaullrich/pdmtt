package com.example.app;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText editPeso, editAltura;
    Button btnCalcular;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Referência para os componentes
        editPeso = findViewById(R.id.editPeso);
        editAltura = findViewById(R.id.editAltura);
        btnCalcular = findViewById(R.id.btnCalcular);

        // Ação do botão calcular
        btnCalcular.setOnClickListener(v -> {

            // Verifica se os campos estão preenchidos
            if (editPeso.getText().toString().isEmpty() || editAltura.getText().toString().isEmpty()) {
                Toast.makeText(MainActivity.this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Converte valores
            float peso = Float.parseFloat(editPeso.getText().toString());
            float altura = Float.parseFloat(editAltura.getText().toString());

            // Calcula IMC
            float imc = peso / (altura * altura);

            // Envia dados via Intent com Bundle
            Intent i = new Intent(MainActivity.this, ResultadoActivity.class);
            Bundle bundle = new Bundle();
            bundle.putFloat("imc", imc);
            i.putExtras(bundle);

            startActivity(i);
        });
    }
}
