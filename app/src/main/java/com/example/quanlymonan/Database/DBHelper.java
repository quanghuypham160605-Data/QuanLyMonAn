package com.example.quanlymonan.Database;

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

        createTableHoaDon(db);

        // Món chính
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES('Bún chả',50000,'Món chính','Đặc sản Hà Nội thơm ngon','https://images.unsplash.com/photo-1546069901-ba9599a7e63c?auto=format&fit=crop&w=400&q=80')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES('Cơm rang thập cẩm',40000,'Món chính','Đầy đủ giò, lạp xưởng, rau củ','https://images.unsplash.com/photo-1603133872878-684f208fb84b?auto=format&fit=crop&w=400&q=80')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES('Gà chiên mắm',65000,'Món chính','Đậm đà, giòn rụm','https://images.unsplash.com/photo-1562967914-608f82629710?auto=format&fit=crop&w=400&q=80')");

        // Món nước
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES('Phở bò Bát Đàn',45000,'Món nước','Nước dùng ngọt thanh từ xương','https://images.unsplash.com/photo-1582878826629-29b7ad1cdc43?auto=format&fit=crop&w=400&q=80')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES('Bún riêu cua',40000,'Món nước','Đậm đà hương vị đồng quê','https://images.unsplash.com/photo-1617093727343-374698b1b08d?auto=format&fit=crop&w=400&q=80')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES('Hủ tiếu Nam Vang',50000,'Món nước','Tôm, thịt, trứng cút đượm vị','https://images.unsplash.com/photo-1569718212165-3a8278d5f624?auto=format&fit=crop&w=400&q=80')");

        // Đồ uống
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES('Cà phê sữa đá',25000,'Đồ uống','Cà phê nguyên chất đậm đà','https://images.unsplash.com/photo-1517701604599-bb29b565090c?auto=format&fit=crop&w=400&q=80')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES('Trà đào cam sả',35000,'Đồ uống','Thanh mát giải nhiệt','https://images.unsplash.com/photo-1556679343-c7306c1976bc?auto=format&fit=crop&w=400&q=80')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES('Nước ép cam tươi',30000,'Đồ uống','Giàu Vitamin C bổ dưỡng','https://images.unsplash.com/photo-1600271886742-f049cd451bba?auto=format&fit=crop&w=400&q=80')");

        // Khác
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES('Nem rán Hà Nội',30000,'Khác','Giòn rụm, vỏ mỏng','https://images.unsplash.com/photo-1541544741938-0af808871cc0?auto=format&fit=crop&w=400&q=80')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES('Khoai tây chiên',25000,'Khác','Kèm sốt mayonaise béo ngậy','https://images.unsplash.com/photo-1573080496219-bb080dd4f877?auto=format&fit=crop&w=400&q=80')");
        db.execSQL("INSERT INTO MonAn(tenMon,gia,loaiMon,moTa,hinhAnh) VALUES('Chè Thái',20000,'Khác','Tráng miệng ngọt mát','https://images.unsplash.com/photo-1563805042-7684c019e1cb?auto=format&fit=crop&w=400&q=80')");
    }

    @Override
    public void onOpen(SQLiteDatabase db) {
        super.onOpen(db);
        createTableHoaDon(db);
    }

    private void createTableHoaDon(SQLiteDatabase db) {
        String sqlHoaDon = "CREATE TABLE IF NOT EXISTS HoaDon(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "maHoaDon TEXT," +
                "ngayGio TEXT," +
                "tongSoLuong INTEGER," +
                "tongTien INTEGER," +
                "chiTiet TEXT)";
        db.execSQL(sqlHoaDon);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS MonAn");
        db.execSQL("DROP TABLE IF EXISTS HoaDon");
        onCreate(db);
    }
}