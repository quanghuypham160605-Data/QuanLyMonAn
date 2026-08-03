package com.example.quanlymonan;

public class ThucDonItem {
    private MonAn monAn;
    private int soLuong;

    public ThucDonItem(MonAn monAn, int soLuong) {
        this.monAn = monAn;
        this.soLuong = soLuong;
    }

    public MonAn getMonAn() {
        return monAn;
    }

    public void setMonAn(MonAn monAn) {
        this.monAn = monAn;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public int getThanhTien() {
        return monAn != null ? monAn.getGia() * soLuong : 0;
    }
}
