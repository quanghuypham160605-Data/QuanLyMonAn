package com.example.quanlymonan.Database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DBHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "QuanLyMonAn.db";

    public DBHelper(@Nullable Context context) {
        super(context, DB_NAME, null, 2);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String sql = "CREATE TABLE MonAn(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "tenMon TEXT," +
                "gia INTEGER," +
                "loaiMon TEXT," +
                "moTa TEXT)";

        db.execSQL(sql);
        // Món chính
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa) VALUES('Bún chả',50000,'Món chính','Đặc sản Hà Nội thơm ngon')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa) VALUES('Cơm rang thập cẩm',40000,'Món chính','Đầy đủ giò, lạp xưởng, rau củ')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa) VALUES('Gà chiên mắm',65000,'Món chính','Đậm đà, giòn rụm')");
        
        // Món nước
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa) VALUES('Phở bò Bát Đàn',45000,'Món nước','Nước dùng ngọt thanh từ xương')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa) VALUES('Bún riêu cua',40000,'Món nước','Đậm đà hương vị đồng quê')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa) VALUES('Hủ tiếu Nam Vang',50000,'Món nước','Tôm, thịt, trứng cút đượm vị')");

        // Đồ uống
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa) VALUES('Cà phê sữa đá',25000,'Đồ uống','Cà phê nguyên chất đậm đà')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa) VALUES('Trà đào cam sả',35000,'Đồ uống','Thanh mát giải nhiệt')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa) VALUES('Nước ép cam tươi',30000,'Đồ uống','Giàu Vitamin C bổ dưỡng')");

        // Khác
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa) VALUES('Nem rán Hà Nội',30000,'Khác','Giòn rụm, vỏ mỏng')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa) VALUES('Khoai tây chiên',25000,'Khác','Kèm sốt mayonaise béo ngậy')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa) VALUES('Chè Thái',20000,'Khác','Tráng miệng ngọt mát')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS MonAn");
        onCreate(db);
    }
}