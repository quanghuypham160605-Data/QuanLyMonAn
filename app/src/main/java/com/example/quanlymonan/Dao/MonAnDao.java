package com.example.quanlymonan.Dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.quanlymonan.Database.DBHelper;
import com.example.quanlymonan.MonAn;

import java.util.ArrayList;

public class MonAnDao {

    DBHelper dbHelper;

    public MonAnDao(Context context) {
        dbHelper = new DBHelper(context);
    }

    public ArrayList<MonAn> getAll() {
        ArrayList<MonAn> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM MonAn", null);

        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);
            String ten = cursor.getString(1);
            int gia = cursor.getInt(2);
            String loai = cursor.getString(3);
            String moTa = cursor.getString(4);
            String hinhAnh = cursor.getColumnCount() > 5 ? cursor.getString(5) : "";

            list.add(new MonAn(id, ten, gia, loai, moTa, hinhAnh));
        }

        cursor.close();
        return list;
    }

    public ArrayList<MonAn> getByLoai(String loaiMon) {
        if (loaiMon == null || loaiMon.isEmpty() || loaiMon.equalsIgnoreCase("Tất cả")) {
            return getAll();
        }

        ArrayList<MonAn> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM MonAn WHERE loaiMon = ?", new String[]{loaiMon});

        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);
            String ten = cursor.getString(1);
            int gia = cursor.getInt(2);
            String loai = cursor.getString(3);
            String moTa = cursor.getString(4);
            String hinhAnh = cursor.getColumnCount() > 5 ? cursor.getString(5) : "";

            list.add(new MonAn(id, ten, gia, loai, moTa, hinhAnh));
        }

        cursor.close();
        return list;
    }

    public ArrayList<MonAn> searchByTenAndLoai(String keyword, String loaiMon) {
        ArrayList<MonAn> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String query;
        String[] args;

        if (loaiMon == null || loaiMon.isEmpty() || loaiMon.equalsIgnoreCase("Tất cả")) {
            query = "SELECT * FROM MonAn WHERE tenMon LIKE ?";
            args = new String[]{"%" + keyword + "%"};
        } else {
            query = "SELECT * FROM MonAn WHERE tenMon LIKE ? AND loaiMon = ?";
            args = new String[]{"%" + keyword + "%", loaiMon};
        }

        Cursor cursor = db.rawQuery(query, args);

        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);
            String ten = cursor.getString(1);
            int gia = cursor.getInt(2);
            String loai = cursor.getString(3);
            String moTa = cursor.getString(4);
            String hinhAnh = cursor.getColumnCount() > 5 ? cursor.getString(5) : "";

            list.add(new MonAn(id, ten, gia, loai, moTa, hinhAnh));
        }

        cursor.close();
        return list;
    }

    public long insert(MonAn monAn) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("tenMon", monAn.getTenmon());
        values.put("gia", monAn.getGia());
        values.put("loaiMon", monAn.getLoaimon());
        values.put("moTa", monAn.getMota());
        values.put("hinhAnh", monAn.getHinhAnh());

        return db.insert("MonAn", null, values);
    }

    public int update(MonAn monAn) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("tenMon", monAn.getTenmon());
        values.put("gia", monAn.getGia());
        values.put("loaiMon", monAn.getLoaimon());
        values.put("moTa", monAn.getMota());
        values.put("hinhAnh", monAn.getHinhAnh());

        return db.update(
                "MonAn",
                values,
                "id=?",
                new String[]{String.valueOf(monAn.getId())}
        );
    }

    public int delete(int id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        return db.delete(
                "MonAn",
                "id=?",
                new String[]{String.valueOf(id)}
        );
    }

    public int getTongSoMon() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM MonAn", null);

        int tong = 0;
        if (cursor.moveToFirst()) {
            tong = cursor.getInt(0);
        }

        cursor.close();
        return tong;
    }

    public int getTongTien() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT SUM(gia) FROM MonAn", null);

        int tong = 0;
        if (cursor.moveToFirst()) {
            tong = cursor.getInt(0);
        }

        cursor.close();
        return tong;
    }
}