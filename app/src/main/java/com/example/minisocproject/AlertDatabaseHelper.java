package com.example.minisocproject;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class AlertDatabaseHelper extends SQLiteOpenHelper {

    private static final String DBNAME = "MiniSOC.db";
    private static final int DBVERSION = 1;

    public static final String TABLE_NAME = "SecurityAlerts";

    public static final String COL_ID = "alert_id";
    public static final String COL_NAME = "alert_name";
    public static final String COL_IP = "source_ip";
    public static final String COL_TYPE = "alert_type";
    public static final String COL_SEVERITY = "severity";

    public AlertDatabaseHelper(Context context) {
        super(context, DBNAME, null, DBVERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NAME + " TEXT, "
                + COL_IP + " TEXT, "
                + COL_TYPE + " TEXT, "
                + COL_SEVERITY + " TEXT)";

        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public long insertData(String name, String ip, String type, String severity) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_NAME, name);
        cv.put(COL_IP, ip);
        cv.put(COL_TYPE, type);
        cv.put(COL_SEVERITY, severity);

        return db.insert(TABLE_NAME, null, cv);
    }

    public Cursor readData() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
    }

    public boolean updateData(int id, String name, String ip, String type, String severity) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_NAME, name);
        cv.put(COL_IP, ip);
        cv.put(COL_TYPE, type);
        cv.put(COL_SEVERITY, severity);

        int result = db.update(
                TABLE_NAME,
                cv,
                COL_ID + " = ?",
                new String[]{String.valueOf(id)}
        );
        return result > 0;
    }

    public boolean deleteData(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(
                TABLE_NAME,
                COL_ID + " = ?",
                new String[]{String.valueOf(id)}
        );
        return result > 0;
    }
}
