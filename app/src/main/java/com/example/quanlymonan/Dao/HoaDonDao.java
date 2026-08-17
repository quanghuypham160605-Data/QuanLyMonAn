package com.example.quanlymonan.Dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.quanlymonan.Database.DBHelper;
import com.example.quanlymonan.HoaDon;

import java.util.ArrayList;

public class HoaDonDao {

    private final DBHelper dbHelper;

    public HoaDonDao(Context context) {
        dbHelper = new DBHelper(context);
    }

    public boolean insert(HoaDon hoaDon) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("maHoaDon", hoaDon.getMaHoaDon());
        values.put("ngayGio", hoaDon.getNgayGio());
        values.put("tongSoLuong", hoaDon.getTongSoLuong());
        values.put("tongTien", hoaDon.getTongTien());
        values.put("chiTiet", hoaDon.getChiTiet());

        long result = db.insert("HoaDon", null, values);
        return result > 0;
    }

    public ArrayList<HoaDon> getAll() {
        ArrayList<HoaDon> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM HoaDon ORDER BY id DESC", null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String maHD = cursor.getString(cursor.getColumnIndexOrThrow("maHoaDon"));
                String ngayGio = cursor.getString(cursor.getColumnIndexOrThrow("ngayGio"));
                int tongSL = cursor.getInt(cursor.getColumnIndexOrThrow("tongSoLuong"));
                int tongTien = cursor.getInt(cursor.getColumnIndexOrThrow("tongTien"));
                String chiTiet = cursor.getString(cursor.getColumnIndexOrThrow("chiTiet"));

                HoaDon item = new HoaDon(id, maHD, ngayGio, tongSL, tongTien, chiTiet);
                list.add(item);
            } while (cursor.moveToNext());

            cursor.close();
        }

        return list;
    }

    public int getTongDoanhThu() {
        int total = 0;
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT SUM(tongTien) FROM HoaDon", null);

        if (cursor != null && cursor.moveToFirst()) {
            total = cursor.getInt(0);
            cursor.close();
        }

        return total;
    }

    public int getTongSoHoaDon() {
        int total = 0;
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM HoaDon", null);

        if (cursor != null && cursor.moveToFirst()) {
            total = cursor.getInt(0);
            cursor.close();
        }

        return total;
    }
}
