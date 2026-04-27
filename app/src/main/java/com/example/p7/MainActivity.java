package com.example.p7;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    EditText etName;
    RecyclerView recycler;
    DBHelper db;
    ArrayList<String> list;
    ArrayAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etName = findViewById(R.id.etName);
        recycler = findViewById(R.id.recycler);

        db = new DBHelper(this);
        // Restore instance state
        if (savedInstanceState != null) {
            etName.setText(savedInstanceState.getString("name"));
        }
        // SharedPreferences Save
        findViewById(R.id.btnSavePref).setOnClickListener(v -> {
            SharedPreferences sp = getSharedPreferences("MyPref", MODE_PRIVATE);
            sp.edit().putString("name", etName.getText().toString()).apply();
        });

        // SharedPreferences Load
        findViewById(R.id.btnLoadPref).setOnClickListener(v -> {
            SharedPreferences sp = getSharedPreferences("MyPref", MODE_PRIVATE);
            etName.setText(sp.getString("name", ""));
        });
        // Insert into DB
        findViewById(R.id.btnInsert).setOnClickListener(v -> {
            db.insert(etName.getText().toString());
        });

        // View DB
        findViewById(R.id.btnView).setOnClickListener(v -> {
            list = db.getAll();
            recycler.setLayoutManager(new LinearLayoutManager(this));
            recycler.setAdapter(new SimpleAdapter(list, db));
        });
    }

    // Save instance state
    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putString("name", etName.getText().toString());
        super.onSaveInstanceState(outState);
    }
}