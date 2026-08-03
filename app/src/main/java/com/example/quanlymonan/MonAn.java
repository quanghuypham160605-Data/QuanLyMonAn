package com.example.quanlymonan;

public class MonAn {
    private int id;
    private String tenmon;
    private int gia;
    private String loaimon;
    private String mota;
    private String hinhAnh;

    public MonAn() {
    }

    public MonAn(int id, String tenmon, int gia, String loaimon, String mota) {
        this.id = id;
        this.tenmon = tenmon;
        this.gia = gia;
        this.loaimon = loaimon;
        this.mota = mota;
        this.hinhAnh = "";
    }

    public MonAn(int id, String tenmon, int gia, String loaimon, String mota, String hinhAnh) {
        this.id = id;
        this.tenmon = tenmon;
        this.gia = gia;
        this.loaimon = loaimon;
        this.mota = mota;
        this.hinhAnh = hinhAnh;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTenmon() {
        return tenmon;
    }

    public void setTenmon(String tenmon) {
        this.tenmon = tenmon;
    }

    public int getGia() {
        return gia;
    }

    public void setGia(int gia) {
        this.gia = gia;
    }

    public String getLoaimon() {
        return loaimon;
    }

    public void setLoaimon(String loaimon) {
        this.loaimon = loaimon;
    }

    public String getMota() {
        return mota;
    }

    public void setMota(String mota) {
        this.mota = mota;
    }

    public String getHinhAnh() {
        return hinhAnh;
    }

    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }
}
