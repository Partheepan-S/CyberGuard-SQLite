package com.example.minisocproject;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnAddAlert, btnManageAlerts;
    TextView txtTotalAlerts, txtCriticalAlerts;
    AlertDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());

            v.setPadding(
                    systemBars.left,
                    systemBars.top,
                    systemBars.right,
                    systemBars.bottom
            );

            return insets;
        });

        btnAddAlert = findViewById(R.id.btnAddAlert);
        btnManageAlerts = findViewById(R.id.btnManageAlerts);

        txtTotalAlerts = findViewById(R.id.txtTotalAlerts);
        txtCriticalAlerts = findViewById(R.id.txtCriticalAlerts);

        dbHelper = new AlertDatabaseHelper(this);

        btnAddAlert.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddAlertActivity.class);
            startActivity(intent);
        });

        btnManageAlerts.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ManageAlertsActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateDashboardCounts();
    }

    private void updateDashboardCounts() {
        Cursor cursor = dbHelper.readData();
        int total = 0;
        int critical = 0;

        if (cursor != null) {
            total = cursor.getCount();
            while (cursor.moveToNext()) {
                String severity = cursor.getString(cursor.getColumnIndexOrThrow(AlertDatabaseHelper.COL_SEVERITY));
                if ("Critical".equalsIgnoreCase(severity)) {
                    critical++;
                }
            }
            cursor.close();
        }

        txtTotalAlerts.setText(String.valueOf(total));
        txtCriticalAlerts.setText(String.valueOf(critical));
    }
}
