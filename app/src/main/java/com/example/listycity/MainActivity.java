package com.example.listycity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {
    ListView cityList;
    ArrayAdapter<String> cityAdapter;
    ArrayList<String> dataList;
    Button addButton;
    Button deleteButton;
    int selectedIndex = -1;
    EditText cityInput;
    Button confirmButton;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        cityList=findViewById(R.id.city_list);
        addButton = findViewById(R.id.add_city_button);
        deleteButton = findViewById(R.id.delete_city_button);
        String []cities={"Edmonton", "Vancouver", "Moscow", "Sydney", "Berlin", "Vienna", "Tokyo", "Beijing", "Osaka", "New Delhi"};
        dataList=new ArrayList<>();
        dataList.addAll(Arrays.asList(cities));
        cityAdapter=new ArrayAdapter<>(this, R.layout.content, dataList);
        cityList.setAdapter(cityAdapter);
        cityList.setOnItemClickListener((parent, view, position, id) -> {selectedIndex = position;});
        cityInput = findViewById(R.id.city_input);
        confirmButton = findViewById(R.id.confirm_button);

        addButton.setOnClickListener(v -> {
            cityInput.setVisibility(View.VISIBLE);
            confirmButton.setVisibility(View.VISIBLE);
        });

        confirmButton.setOnClickListener(v -> {

            String name = cityInput.getText().toString().trim();

            if (!name.isEmpty()) {
                dataList.add(name);
                cityAdapter.notifyDataSetChanged();
            }

            cityInput.setText("");

            // Hide again
            cityInput.setVisibility(View.GONE);
            confirmButton.setVisibility(View.GONE);
        });

        deleteButton.setOnClickListener(v -> {

            if (selectedIndex != -1) {
                dataList.remove(selectedIndex);
                cityAdapter.notifyDataSetChanged();
                selectedIndex = -1;
            } else {
                Toast.makeText(MainActivity.this,
                        "Select a city first",
                        Toast.LENGTH_SHORT).show();
            }
        });



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}