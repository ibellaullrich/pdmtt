package com.example.sqliteapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText editTexto;
    Button btnSalvar;
    ListView listView;
   // DBHelper db;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTexto = findViewById(R.id.editTexto);
        btnSalvar = findViewById(R.id.btnSalvar);
        listView = findViewById(R.id.listView);

        //db = new DBHelper(this);


        atualizarLista();

        btnSalvar.setOnClickListener(v -> {
            String texto = editTexto.getText().toString();

            if (texto.isEmpty()) {
                Toast.makeText(this, "Digite algo!", Toast.LENGTH_SHORT).show();
                return;
            }


            //db.inserirTexto(texto);

            editTexto.setText("");


            atualizarLista();

            Toast.makeText(this, "Texto salvo!", Toast.LENGTH_SHORT).show();
        });
    }

    private void atualizarLista() {
        ArrayList<String> lista = db.listarTextos();

        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                lista);

        listView.setAdapter(adapter);
    }
}
