package com.example.quanlymonan;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DBHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "QuanLyMonAn.db";

    public DBHelper(@Nullable Context context) {
        super(context, DB_NAME, null, 3);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String sql = "CREATE TABLE MonAn(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "tenMon TEXT," +
                "gia INTEGER," +
                "loaiMon TEXT," +
                "moTa TEXT," +
                "hinhAnh TEXT)";

        db.execSQL(sql);

        // Món chính
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES(" +
                "'Bún chả', 50000, 'Món chính', '', 'https://images.unsplash.com/photo-1541544741938-0af808871cc0?auto=format&fit=crop&w=400&q=80')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES(" +
                "'Cơm rang thập cẩm', 40000, 'Món chính', '', 'https://images.unsplash.com/photo-1603133872878-684f208fb84b?auto=format&fit=crop&w=400&q=80')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES(" +
                "'Gà chiên mắm', 65000, 'Món chính', '', 'https://images.unsplash.com/photo-1626082927389-6cd097cdc6ec?auto=format&fit=crop&w=400&q=80')");

        // Món nước
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES(" +
                "'Phở bò Bát Đàn', 45000, 'Món nước', '', 'https://images.unsplash.com/photo-1582878826629-29b7ad1cdc43?auto=format&fit=crop&w=400&q=80')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES(" +
                "'Bún riêu cua', 40000, 'Món nước', '', 'https://images.unsplash.com/photo-1569718212165-3a8278d5f624?auto=format&fit=crop&w=400&q=80')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES(" +
                "'Hủ tiếu Nam Vang', 50000, 'Món nước', '', 'https://images.unsplash.com/photo-1617093727343-374698b1b08d?auto=format&fit=crop&w=400&q=80')");

        // Đồ uống
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES(" +
                "'Cà phê sữa đá', 25000, 'Đồ uống', '', 'https://images.unsplash.com/photo-1514432324607-a09d9b4aefdd?auto=format&fit=crop&w=400&q=80')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES(" +
                "'Trà đào cam sả', 35000, 'Đồ uống', '', 'https://images.unsplash.com/photo-1556679343-c7306c1976bc?auto=format&fit=crop&w=400&q=80')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES(" +
                "'Nước ép cam tươi', 30000, 'Đồ uống', '', 'https://images.unsplash.com/photo-1613478223719-2ab802602423?auto=format&fit=crop&w=400&q=80')");

        // Khác
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES(" +
                "'Nem rán Hà Nội', 30000, 'Khác', '', 'https://images.unsplash.com/photo-1544025162-d76694265947?auto=format&fit=crop&w=400&q=80')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES(" +
                "'Khoai tây chiên', 25000, 'Khác', '', 'https://images.unsplash.com/photo-1573080496219-bb080dd4f877?auto=format&fit=crop&w=400&q=80')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES(" +
                "'Chè Thái', 20000, 'Khác', '', 'https://images.unsplash.com/photo-1563805042-7684c019e1cb?auto=format&fit=crop&w=400&q=80')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS MonAn");
        onCreate(db);
    }
}
