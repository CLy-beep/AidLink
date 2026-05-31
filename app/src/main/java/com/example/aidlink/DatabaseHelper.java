package com.example.aidlink;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "AidLinkDB";
    private static final int DB_VERSION = 3;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL(
                "CREATE TABLE IF NOT EXISTS users (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "full_name TEXT, " +
                        "address TEXT, " +
                        "contact TEXT, " +
                        "category TEXT, " +
                        "email TEXT UNIQUE, " +
                        "password TEXT)"
        );

        db.execSQL(
                "CREATE TABLE IF NOT EXISTS applications (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "program TEXT, " +
                        "reason TEXT, " +
                        "documents TEXT, " +
                        "reference_no TEXT, " +
                        "status TEXT)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS applications");
        onCreate(db);
    }

    @Override
    public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        onUpgrade(db, oldVersion, newVersion);
    }

    // REGISTER
    public boolean registerUser(String fullName, String address, String contact,
                                String category, String email, String password) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("full_name", fullName);
        values.put("address", address);
        values.put("contact", contact);
        values.put("category", category);
        values.put("email", email);
        values.put("password", password);

        long result = db.insert("users", null, values);
        db.close();
        return result != -1;
    }

    // LOGIN
    public String loginUser(String email, String password) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT full_name FROM users WHERE email=? AND password=?",
                new String[]{email, password}
        );

        String name = null;

        if (cursor.moveToFirst()) {
            name = cursor.getString(0);
        }

        cursor.close();
        db.close();

        return name;
    }

    // SUBMIT APPLICATION
    public boolean submitApplication(String program,
                                     String reason,
                                     String documents,
                                     String referenceNo) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("program", program);
        values.put("reason", reason);
        values.put("documents", documents);
        values.put("reference_no", referenceNo);
        values.put("status", "Pending");

        long result = db.insert("applications", null, values);
        db.close();

        return result != -1;
    }

    // GET ALL APPLICATIONS
    public Cursor getAllApplications() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT * FROM applications ORDER BY id DESC",
                null
        );
    }
}