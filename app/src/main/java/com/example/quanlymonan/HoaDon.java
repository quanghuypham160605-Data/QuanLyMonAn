package com.example.quanlymonan;

public class HoaDon {
    private int id;
    private String maHoaDon;
    private String ngayGio;
    private int tongSoLuong;
    private int tongTien;
    private String chiTiet;

    public HoaDon() {
    }

    public HoaDon(int id, String maHoaDon, String ngayGio, int tongSoLuong, int tongTien, String chiTiet) {
        this.id = id;
        this.maHoaDon = maHoaDon;
        this.ngayGio = ngayGio;
        this.tongSoLuong = tongSoLuong;
        this.tongTien = tongTien;
        this.chiTiet = chiTiet;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMaHoaDon() {
        return maHoaDon;
    }

    public void setMaHoaDon(String maHoaDon) {
        this.maHoaDon = maHoaDon;
    }

    public String getNgayGio() {
        return ngayGio;
    }

    public void setNgayGio(String ngayGio) {
        this.ngayGio = ngayGio;
    }

    public int getTongSoLuong() {
        return tongSoLuong;
    }

    public void setTongSoLuong(int tongSoLuong) {
        this.tongSoLuong = tongSoLuong;
    }

    public int getTongTien() {
        return tongTien;
    }

    public void setTongTien(int tongTien) {
        this.tongTien = tongTien;
    }

    public String getChiTiet() {
        return chiTiet;
    }

    public void setChiTiet(String chiTiet) {
        this.chiTiet = chiTiet;
    }
}
