package com.example.myapp;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);

        // Данные для списка
        List<Map<String, String>> data = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            Map<String, String> item = new HashMap<>();
            item.put("name", "Элемент " + i);
            item.put("info", "Описание " + i);
            data.add(item);
        }

        String[] from = {"name", "info"};
        int[] to = {android.R.id.text1, android.R.id.text2};

        SimpleAdapter adapter = new SimpleAdapter(this, data,
                android.R.layout.simple_list_item_2, from, to);

        listView.setAdapter(adapter);

        Toast.makeText(this, "Список загружен", Toast.LENGTH_SHORT).show();
    }
}
