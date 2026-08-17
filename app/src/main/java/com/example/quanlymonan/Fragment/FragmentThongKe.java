package com.example.quanlymonan.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quanlymonan.Adapter.LichSuHoaDonAdapter;
import com.example.quanlymonan.Dao.HoaDonDao;
import com.example.quanlymonan.Dao.MonAnDao;
import com.example.quanlymonan.HoaDon;
import com.example.quanlymonan.R;
import com.example.quanlymonan.ThucDonManager;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class FragmentThongKe extends Fragment {

    private TextView txtTongMon, txtTongTien, txtTongMonKho, txtDoanhThu, txtSoHoaDon, txtLichSuEmpty;
    private RecyclerView rvLichSuHoaDon;
    private Button btnXuatHoaDon;

    private MonAnDao monAnDao;
    private HoaDonDao hoaDonDao;

    private LichSuHoaDonAdapter lichSuAdapter;
    private ArrayList<HoaDon> lichSuList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_thong_ke, container, false);

        txtTongMon = view.findViewById(R.id.txtTongMon);
        txtTongTien = view.findViewById(R.id.txtTongTien);
        txtTongMonKho = view.findViewById(R.id.txtTongMonKho);
        txtDoanhThu = view.findViewById(R.id.txtDoanhThu);
        txtSoHoaDon = view.findViewById(R.id.txtSoHoaDon);
        txtLichSuEmpty = view.findViewById(R.id.txtLichSuEmpty);
        rvLichSuHoaDon = view.findViewById(R.id.rvLichSuHoaDon);
        btnXuatHoaDon = view.findViewById(R.id.btnXuatHoaDon);

        monAnDao = new MonAnDao(getContext());
        hoaDonDao = new HoaDonDao(getContext());

        rvLichSuHoaDon.setLayoutManager(new LinearLayoutManager(getContext()));

        capNhatThongKe();

        if (btnXuatHoaDon != null) {
            btnXuatHoaDon.setOnClickListener(v -> {
                if (ThucDonManager.getInstance().getThucDonList().isEmpty()) {
                    Toast.makeText(getContext(), "Chưa có món nào trong thực đơn để xuất hóa đơn!", Toast.LENGTH_SHORT).show();
                } else {
                    Navigation.findNavController(v).navigate(R.id.fragmentHoaDon);
                }
            });
        }

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        capNhatThongKe();
    }

    private void capNhatThongKe() {
        DecimalFormat formatter = new DecimalFormat("#,### đ");

        // 1. Lấy thông tin Thực đơn đang chọn hiện tại
        int tongSoMonDaChon = ThucDonManager.getInstance().getTongSoLuong();
        int tongTienDaChon = ThucDonManager.getInstance().getTongTien();

        if (txtTongMon != null) {
            txtTongMon.setText(tongSoMonDaChon + " phần");
        }

        if (txtTongTien != null) {
            txtTongTien.setText(formatter.format(tongTienDaChon));
        }

        // 2. Lấy thông tin Món trong kho
        if (txtTongMonKho != null && monAnDao != null) {
            int tongSoMonTrongKho = monAnDao.getTongSoMon();
            txtTongMonKho.setText(tongSoMonTrongKho + " món");
        }

        // 3. Lấy thông tin Doanh thu & Tổng số hóa đơn đã thanh toán từ DB
        if (hoaDonDao != null) {
            int tongDoanhThu = hoaDonDao.getTongDoanhThu();
            int tongSoHD = hoaDonDao.getTongSoHoaDon();

            if (txtDoanhThu != null) {
                txtDoanhThu.setText(formatter.format(tongDoanhThu));
            }

            if (txtSoHoaDon != null) {
                txtSoHoaDon.setText(tongSoHD + " hóa đơn");
            }

            // 4. Cập nhật danh sách Lịch sử hóa đơn đã thanh toán
            lichSuList = hoaDonDao.getAll();
            lichSuAdapter = new LichSuHoaDonAdapter(lichSuList);
            rvLichSuHoaDon.setAdapter(lichSuAdapter);

            if (txtLichSuEmpty != null) {
                txtLichSuEmpty.setVisibility(lichSuList.isEmpty() ? View.VISIBLE : View.GONE);
            }
        }
    }
}