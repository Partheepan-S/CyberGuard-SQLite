package com.example.minisocproject;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DeleteAlertActivity extends AppCompatActivity {

    EditText edtDeleteAlertId;
    Button btnDeleteAlert, btnBack;
    TextView txtDeleteResult;

    AlertDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_alert);

        edtDeleteAlertId = findViewById(R.id.edtDeleteAlertId);
        btnDeleteAlert = findViewById(R.id.btnDeleteAlert);
        btnBack = findViewById(R.id.btnBack);
        txtDeleteResult = findViewById(R.id.txtDeleteResult);

        dbHelper = new AlertDatabaseHelper(this);

        btnDeleteAlert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteSecurityAlert();
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void deleteSecurityAlert() {
        String idStr = edtDeleteAlertId.getText().toString().trim();

        if (TextUtils.isEmpty(idStr)) {
            Toast.makeText(this, "Please enter an Alert ID", Toast.LENGTH_SHORT).show();
            txtDeleteResult.setText("Error: Alert ID is required.");
            return;
        }

        int id = Integer.parseInt(idStr);

        boolean isDeleted = dbHelper.deleteData(id);

        if (isDeleted) {
            txtDeleteResult.setText("Alert deleted successfully!");
            Toast.makeText(this, "Alert Deleted!", Toast.LENGTH_SHORT).show();
            edtDeleteAlertId.setText("");
        } else {
            txtDeleteResult.setText("Failed to delete. Alert ID not found.");
            Toast.makeText(this, "Delete Failed! Check Alert ID.", Toast.LENGTH_SHORT).show();
        }
    }
}
