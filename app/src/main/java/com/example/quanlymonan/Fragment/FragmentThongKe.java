package com.example.quanlymonan.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.quanlymonan.Dao.MonAnDao;
import com.example.quanlymonan.R;
import com.example.quanlymonan.ThucDonManager;

import java.text.DecimalFormat;

public class FragmentThongKe extends Fragment {

    private TextView txtTongMon;
    private TextView txtTongTien;
    private TextView txtTongMonKho;

    private MonAnDao dao;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_thong_ke, container, false);

        txtTongMon = view.findViewById(R.id.txtTongMon);
        txtTongTien = view.findViewById(R.id.txtTongTien);
        txtTongMonKho = view.findViewById(R.id.txtTongMonKho);

        dao = new MonAnDao(getContext());

        capNhatThongKe();

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        capNhatThongKe();
    }

    private void capNhatThongKe() {
        // Lấy tổng số lượng (số phần món ăn) và tổng tiền từ Thực đơn đã chọn
        int tongSoMonDaChon = ThucDonManager.getInstance().getTongSoLuong();
        int tongTienDaChon = ThucDonManager.getInstance().getTongTien();

        DecimalFormat formatter = new DecimalFormat("#,### đ");

        if (txtTongMon != null) {
            txtTongMon.setText(tongSoMonDaChon + " phần");
        }

        if (txtTongTien != null) {
            txtTongTien.setText(formatter.format(tongTienDaChon));
        }

        if (txtTongMonKho != null && dao != null) {
            int tongSoMonTrongKho = dao.getTongSoMon();
            txtTongMonKho.setText(tongSoMonTrongKho + " món");
        }
    }
}