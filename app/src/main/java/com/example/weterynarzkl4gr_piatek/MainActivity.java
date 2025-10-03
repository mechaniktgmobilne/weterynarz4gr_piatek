package com.example.weterynarzkl4gr_piatek;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ArrayList<String> zwierzeta = new ArrayList<>();
        zwierzeta.add("pies");
        zwierzeta.add("kot");
        zwierzeta.add("świnka morska");
        ListView listView = findViewById(R.id.listViewZwierzeta);
        ArrayAdapter<String> arrayAdapter =new ArrayAdapter<>(
                MainActivity.this,
                android.R.layout.simple_list_item_1,
                zwierzeta);
        listView.setAdapter(arrayAdapter);
    }
}