package com.example.minisocproject;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class ManageAlertsActivity extends AppCompatActivity {

    RecyclerView recyclerViewAlerts;
    TextView txtNoAlerts;
    Button btnBack;
    AlertDatabaseHelper dbHelper;
    AlertAdapter adapter;
    Cursor cursor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_alert);

        recyclerViewAlerts = findViewById(R.id.recyclerViewAlerts);
        txtNoAlerts = findViewById(R.id.txtNoAlerts);
        btnBack = findViewById(R.id.btnBack);

        recyclerViewAlerts.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new AlertDatabaseHelper(this);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadAlerts();
    }

    public void loadAlerts() {
        if (cursor != null && !cursor.isClosed()) {
            cursor.close();
        }

        cursor = dbHelper.readData();

        if (cursor == null || cursor.getCount() == 0) {
            txtNoAlerts.setVisibility(View.VISIBLE);
            recyclerViewAlerts.setVisibility(View.GONE);
        } else {
            txtNoAlerts.setVisibility(View.GONE);
            recyclerViewAlerts.setVisibility(View.VISIBLE);
            adapter = new AlertAdapter(cursor);
            recyclerViewAlerts.setAdapter(adapter);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (cursor != null && !cursor.isClosed()) {
            cursor.close();
        }

        dbHelper.close();
    }
}
