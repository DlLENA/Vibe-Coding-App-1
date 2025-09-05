package com.example.clase30825;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class HobbyDao {
    private DBHelper dbHelper;

    public HobbyDao(Context ctx) {
        dbHelper = new DBHelper(ctx);
    }

    public long insert(Hobby h) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("nombre", h.getNombre());
        cv.put("dificultad", h.getDificultad());
        long id = db.insert(DBHelper.TABLE, null, cv);
        db.close();
        return id;
    }

    public int update(Hobby h) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("nombre", h.getNombre());
        cv.put("dificultad", h.getDificultad());
        int rows = db.update(DBHelper.TABLE, cv, "id=?", new String[]{String.valueOf(h.getId())});
        db.close();
        return rows;
    }

    public int delete(long id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int rows = db.delete(DBHelper.TABLE, "id=?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    public Hobby getById(long id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.query(DBHelper.TABLE, null, "id=?", new String[]{String.valueOf(id)}, null, null, null);
        Hobby h = null;
        if (c.moveToFirst()) {
            h = new Hobby(c.getLong(c.getColumnIndexOrThrow("id")),
                    c.getString(c.getColumnIndexOrThrow("nombre")),
                    c.getString(c.getColumnIndexOrThrow("dificultad")));
        }
        c.close();
        db.close();
        return h;
    }

    public List<Hobby> getAll() {
        List<Hobby> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.query(DBHelper.TABLE, null, null, null, null, null, "nombre ASC");
        while (c.moveToNext()) {
            Hobby h = new Hobby(c.getLong(c.getColumnIndexOrThrow("id")),
                    c.getString(c.getColumnIndexOrThrow("nombre")),
                    c.getString(c.getColumnIndexOrThrow("dificultad")));
            list.add(h);
        }
        c.close();
        db.close();
        return list;
    }
}

