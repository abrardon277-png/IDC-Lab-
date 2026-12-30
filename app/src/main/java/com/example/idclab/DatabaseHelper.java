package com.example.idclab;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB = "idc_lab.db";
    public DatabaseHelper(Context c) { super(c, DB, null, 1); }
    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE records (_id INTEGER PRIMARY KEY AUTOINCREMENT, category TEXT, title TEXT, detail TEXT)");
        insertSeed(db, "Equipment", "Microscope", "Available • Lab A");
        insertSeed(db, "Equipment", "Centrifuge", "Available • Lab B");
        insertSeed(db, "Equipment", "Spectrophotometer", "Maintenance • Lab A");
        insertSeed(db, "Booking", "Chemistry Lab", "Monday • 10:00 AM");
        insertSeed(db, "Booking", "Computer Lab", "Tuesday • 12:00 PM");
        insertSeed(db, "Attendance", "Lab Session 01", "Present • 12 Dec");
        insertSeed(db, "Attendance", "Lab Session 02", "Present • 15 Dec");
    }
    private void insertSeed(SQLiteDatabase db, String cat, String title, String detail) {
        ContentValues v = new ContentValues(); v.put("category", cat); v.put("title", title); v.put("detail", detail);
        db.insert("records", null, v);
    }
    @Override public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS records"); onCreate(db);
    }
    public ArrayList<String> getRecords(String category) {
        ArrayList<String> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.query("records", new String[]{"_id","title","detail"},
                "category=?", new String[]{category}, null, null, "_id DESC");
        while (c.moveToNext()) list.add(c.getLong(0) + " | " + c.getString(1) + " — " + c.getString(2));
        c.close(); return list;
    }
    public void addRecord(String category, String title, String detail) {
        ContentValues v = new ContentValues(); v.put("category", category);
        v.put("title", title); v.put("detail", detail);
        getWritableDatabase().insert("records", null, v);
    }
    public void deleteRecord(long id) {
        getWritableDatabase().delete("records", "_id=?", new String[]{String.valueOf(id)});
    }
}
