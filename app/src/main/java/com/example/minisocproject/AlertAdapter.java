package com.example.minisocproject;

import android.content.Intent;
import android.database.Cursor;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

public class
AlertAdapter extends RecyclerView.Adapter<AlertAdapter.AlertViewHolder> {

    private Cursor cursor;

    public AlertAdapter(Cursor cursor) {
        this.cursor = cursor;
    }

    public void swapCursor(Cursor newCursor) {
        if (this.cursor != null) {
            this.cursor.close();
        }
        this.cursor = newCursor;
        notifyDataSetChanged();
    }

    @Override
    public AlertViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_security_alert, parent, false);

        return new AlertViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AlertViewHolder holder, int position) {
        if (cursor != null && cursor.moveToPosition(position)) {
            int id = cursor.getInt(
                    cursor.getColumnIndexOrThrow(AlertDatabaseHelper.COL_ID));

            String name = cursor.getString(
                    cursor.getColumnIndexOrThrow(AlertDatabaseHelper.COL_NAME));

            String ip = cursor.getString(
                    cursor.getColumnIndexOrThrow(AlertDatabaseHelper.COL_IP));

            String type = cursor.getString(
                    cursor.getColumnIndexOrThrow(AlertDatabaseHelper.COL_TYPE));

            String severity = cursor.getString(
                    cursor.getColumnIndexOrThrow(AlertDatabaseHelper.COL_SEVERITY));

            holder.txtAlertId.setText("Alert ID: " + id);
            holder.txtAlertName.setText(name);
            holder.txtSourceIP.setText("Source IP: " + ip);
            holder.txtAlertType.setText("Type: " + type);
            holder.txtAlertSeverity.setText("Severity: " + severity);

            if ("Critical".equalsIgnoreCase(severity)) {
                holder.txtAlertSeverity.setTextColor(Color.parseColor("#EF4444"));
            } else if ("High".equalsIgnoreCase(severity)) {
                holder.txtAlertSeverity.setTextColor(Color.parseColor("#F97316"));
            } else if ("Medium".equalsIgnoreCase(severity)) {
                holder.txtAlertSeverity.setTextColor(Color.parseColor("#EAB308"));
            } else {
                holder.txtAlertSeverity.setTextColor(Color.parseColor("#22C55E"));
            }

            holder.btnItemEdit.setOnClickListener(v -> {
                Intent intent = new Intent(v.getContext(), UpdateAlertActivity.class);
                intent.putExtra("ALERT_ID", String.valueOf(id));
                v.getContext().startActivity(intent);
            });

            holder.btnItemDelete.setOnClickListener(v -> {
                AlertDatabaseHelper dbHelper = new AlertDatabaseHelper(v.getContext());
                boolean isDeleted = dbHelper.deleteData(id);
                if (isDeleted) {
                    Toast.makeText(v.getContext(), "Alert ID " + id + " deleted successfully!", Toast.LENGTH_SHORT).show();
                    if (v.getContext() instanceof ManageAlertsActivity) {
                        ((ManageAlertsActivity) v.getContext()).loadAlerts();
                    }
                } else {
                    Toast.makeText(v.getContext(), "Failed to delete alert", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    @Override
    public int getItemCount() {
        if (cursor == null) {
            return 0;
        }
        return cursor.getCount();
    }

    public static class AlertViewHolder extends RecyclerView.ViewHolder {

        TextView txtAlertId, txtAlertName, txtSourceIP;
        TextView txtAlertType, txtAlertSeverity;
        Button btnItemEdit, btnItemDelete;

        public AlertViewHolder(View itemView) {
            super(itemView);

            txtAlertId = itemView.findViewById(R.id.txtAlertId);
            txtAlertName = itemView.findViewById(R.id.txtAlertName);
            txtSourceIP = itemView.findViewById(R.id.txtSourceIP);
            txtAlertType = itemView.findViewById(R.id.txtAlertType);
            txtAlertSeverity = itemView.findViewById(R.id.txtAlertSeverity);
            btnItemEdit = itemView.findViewById(R.id.btnItemEdit);
            btnItemDelete = itemView.findViewById(R.id.btnItemDelete);
        }
    }
}
