package com.example.quanlymonan;

import java.util.ArrayList;

public class ThucDonManager {
    private static ThucDonManager instance;
    private final ArrayList<ThucDonItem> thucDonList;

    private ThucDonManager() {
        thucDonList = new ArrayList<>();
    }

    public static synchronized ThucDonManager getInstance() {
        if (instance == null) {
            instance = new ThucDonManager();
        }
        return instance;
    }

    public void addMonAn(MonAn monAn) {
        if (monAn == null) return;

        for (ThucDonItem item : thucDonList) {
            boolean sameId = (monAn.getId() > 0 && item.getMonAn().getId() == monAn.getId());
            boolean sameTen = item.getMonAn().getTenmon() != null && item.getMonAn().getTenmon().equalsIgnoreCase(monAn.getTenmon());

            if (sameId || sameTen) {
                item.setSoLuong(item.getSoLuong() + 1);
                return;
            }
        }

        thucDonList.add(new ThucDonItem(monAn, 1));
    }

    public void tangSoLuong(int position) {
        if (position >= 0 && position < thucDonList.size()) {
            ThucDonItem item = thucDonList.get(position);
            item.setSoLuong(item.getSoLuong() + 1);
        }
    }

    public void giamSoLuong(int position) {
        if (position >= 0 && position < thucDonList.size()) {
            ThucDonItem item = thucDonList.get(position);
            if (item.getSoLuong() > 1) {
                item.setSoLuong(item.getSoLuong() - 1);
            } else {
                thucDonList.remove(position);
            }
        }
    }

    public void removeMonAn(int position) {
        if (position >= 0 && position < thucDonList.size()) {
            thucDonList.remove(position);
        }
    }

    public ArrayList<ThucDonItem> getThucDonList() {
        return thucDonList;
    }

    public int getTongSoLuong() {
        int tong = 0;
        for (ThucDonItem item : thucDonList) {
            tong += item.getSoLuong();
        }
        return tong;
    }

    public int getTongTien() {
        int tong = 0;
        for (ThucDonItem item : thucDonList) {
            tong += item.getThanhTien();
        }
        return tong;
    }

    public void clear() {
        thucDonList.clear();
    }
}
