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

public class AddAlertActivity extends AppCompatActivity {

    EditText edtAlertName, edtSourceIP;
    RadioGroup radioGroupAlertType;
    SeekBar seekBarSeverity;
    TextView txtSeverity;
    Button btnSaveAlert;

    AlertDatabaseHelper dbHelper;

    String selectedSeverity = "Low";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_alert);

        edtAlertName = findViewById(R.id.edtAlertName);
        edtSourceIP = findViewById(R.id.edtSourceIP);
        radioGroupAlertType = findViewById(R.id.radioGroupAlertType);
        seekBarSeverity = findViewById(R.id.seekBarSeverity);
        txtSeverity = findViewById(R.id.txtSeverity);
        btnSaveAlert = findViewById(R.id.btnSaveAlert);

        dbHelper = new AlertDatabaseHelper(this);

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

        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        btnSaveAlert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveAlert();
            }
        });
    }

    private void saveAlert() {
        String name = edtAlertName.getText().toString().trim();
        String ip = edtSourceIP.getText().toString().trim();

        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(ip)) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedRadioId = radioGroupAlertType.getCheckedRadioButtonId();
        if (selectedRadioId == -1) {
            Toast.makeText(this, "Please select an alert type", Toast.LENGTH_SHORT).show();
            return;
        }
        RadioButton selectedRadioButton = findViewById(selectedRadioId);
        String alertType = selectedRadioButton.getText().toString();

        long newId = dbHelper.insertData(name, ip, alertType, selectedSeverity);

        if (newId != -1) {
            Toast.makeText(this, "Security Alert Added Successfully! Alert ID: " + newId, Toast.LENGTH_LONG).show();
            finish();
        } else {
            Toast.makeText(this, "Failed to Save Security Alert", Toast.LENGTH_SHORT).show();
        }
    }
}
