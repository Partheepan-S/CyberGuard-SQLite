package com.example.minisocproject;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class UpdateAlertActivity extends AppCompatActivity {

    EditText edtUpdateAlertId, edtUpdateAlertName, edtUpdateSourceIP;
    RadioGroup radioGroupAlertType;
    SeekBar seekBarSeverity;
    TextView txtSeverity, txtUpdateResult;
    Button btnUpdateAlert, btnBack;

    AlertDatabaseHelper dbHelper;

    String selectedSeverity = "Low";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_alert);

        edtUpdateAlertId = findViewById(R.id.edtUpdateAlertId);
        edtUpdateAlertName = findViewById(R.id.edtUpdateAlertName);
        edtUpdateSourceIP = findViewById(R.id.edtUpdateSourceIP);
        radioGroupAlertType = findViewById(R.id.radioGroupAlertType);
        seekBarSeverity = findViewById(R.id.seekBarSeverity);
        txtSeverity = findViewById(R.id.txtSeverity);
        txtUpdateResult = findViewById(R.id.txtUpdateResult);

        btnUpdateAlert = findViewById(R.id.btnUpdateAlert);
        btnBack = findViewById(R.id.btnBack);

        dbHelper = new AlertDatabaseHelper(this);

        if (getIntent() != null && getIntent().hasExtra("ALERT_ID")) {
            String alertIdStr = getIntent().getStringExtra("ALERT_ID");
            edtUpdateAlertId.setText(alertIdStr);
        }

        seekBarSeverity.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                switch (progress) {
                    case 0:
                        selectedSeverity = "Low";
                        txtSeverity.setTextColor(0xFF22C55E);
                        break;
                    case 1:
                        selectedSeverity = "Medium";
                        txtSeverity.setTextColor(0xFFEAB308);
                        break;
                    case 2:
                        selectedSeverity = "High";
                        txtSeverity.setTextColor(0xFFF97316);
                        break;
                    case 3:
                        selectedSeverity = "Critical";
                        txtSeverity.setTextColor(0xFFEF4444);
                        break;
                }
                txtSeverity.setText(selectedSeverity);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        btnUpdateAlert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateSecurityAlert();
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void updateSecurityAlert() {
        String idStr = edtUpdateAlertId.getText().toString().trim();
        String name = edtUpdateAlertName.getText().toString().trim();
        String ip = edtUpdateSourceIP.getText().toString().trim();

        if (TextUtils.isEmpty(idStr) || TextUtils.isEmpty(name) || TextUtils.isEmpty(ip)) {
            Toast.makeText(this, "Please fill in Alert ID, Name, and Source IP", Toast.LENGTH_SHORT).show();
            txtUpdateResult.setText("Error: ID, Name, and Source IP are required.");
            return;
        }

        int selectedRadioId = radioGroupAlertType.getCheckedRadioButtonId();
        if (selectedRadioId == -1) {
            Toast.makeText(this, "Please select an alert type", Toast.LENGTH_SHORT).show();
            return;
        }
        RadioButton selectedRadioButton = findViewById(selectedRadioId);
        String alertType = selectedRadioButton.getText().toString();

        int id = Integer.parseInt(idStr);

        boolean isUpdated = dbHelper.updateData(id, name, ip, alertType, selectedSeverity);

        if (isUpdated) {
            txtUpdateResult.setText("Alert updated successfully!");
            Toast.makeText(this, "Alert Updated!", Toast.LENGTH_SHORT).show();
            clearInputs();
        } else {
            txtUpdateResult.setText("Failed to update. Alert ID not found.");
            Toast.makeText(this, "Update Failed! Check Alert ID.", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearInputs() {
        edtUpdateAlertId.setText("");
        edtUpdateAlertName.setText("");
        edtUpdateSourceIP.setText("");
        radioGroupAlertType.check(R.id.radioMalware);
        seekBarSeverity.setProgress(0);
        txtSeverity.setText("Low");
        txtSeverity.setTextColor(0xFF22C55E);
        selectedSeverity = "Low";
    }
}
