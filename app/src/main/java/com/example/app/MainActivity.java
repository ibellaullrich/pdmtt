package com.example.app;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);


        ArrayList<String> itens = new ArrayList<>();
        itens.add("Maçã");
        itens.add("Banana");
        itens.add("Laranja");
        itens.add("Uva");
        itens.add("Manga");
        itens.add("Abacaxi");
        itens.add("Melancia");
        itens.add("Pêssego");


        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, itens);


        listView.setAdapter(adapter);
    }
}
