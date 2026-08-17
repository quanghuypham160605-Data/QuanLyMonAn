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

import com.example.quanlymonan.Adapter.HoaDonAdapter;
import com.example.quanlymonan.Dao.HoaDonDao;
import com.example.quanlymonan.HoaDon;
import com.example.quanlymonan.R;
import com.example.quanlymonan.ThucDonItem;
import com.example.quanlymonan.ThucDonManager;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

public class FragmentHoaDon extends Fragment {

    private TextView txtMaHoaDon, txtNgayGio, txtTongPhanAn, txtTongTienHoaDon;
    private RecyclerView rvHoaDon;
    private Button btnQuayLai, btnThanhToanHoanTat;
    private HoaDonDao hoaDonDao;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_hoa_don, container, false);

        txtMaHoaDon = view.findViewById(R.id.txtMaHoaDon);
        txtNgayGio = view.findViewById(R.id.txtNgayGio);
        txtTongPhanAn = view.findViewById(R.id.txtTongPhanAn);
        txtTongTienHoaDon = view.findViewById(R.id.txtTongTienHoaDon);
        rvHoaDon = view.findViewById(R.id.rvHoaDon);
        btnQuayLai = view.findViewById(R.id.btnQuayLai);
        btnThanhToanHoanTat = view.findViewById(R.id.btnThanhToanHoanTat);

        hoaDonDao = new HoaDonDao(getContext());

        // Tạo mã hóa đơn ngẫu nhiên và ngày giờ lập
        int randomCode = 1000 + new Random().nextInt(9000);
        String maHD = "#HD-" + randomCode;
        txtMaHoaDon.setText("Mã HĐ: " + maHD);

        String ngayGioNow = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(new Date());
        txtNgayGio.setText(ngayGioNow);

        // Tải danh sách thực đơn đã chọn
        ArrayList<ThucDonItem> list = ThucDonManager.getInstance().getThucDonList();
        HoaDonAdapter adapter = new HoaDonAdapter(list);

        rvHoaDon.setLayoutManager(new LinearLayoutManager(getContext()));
        rvHoaDon.setAdapter(adapter);

        // Hiển thị tổng số phần ăn và tổng tiền
        int tongSoLuong = ThucDonManager.getInstance().getTongSoLuong();
        int tongTien = ThucDonManager.getInstance().getTongTien();

        txtTongPhanAn.setText(tongSoLuong + " phần");

        DecimalFormat formatter = new DecimalFormat("#,### đ");
        txtTongTienHoaDon.setText(formatter.format(tongTien));

        // Bắt sự kiện nút Quay lại
        if (btnQuayLai != null) {
            btnQuayLai.setOnClickListener(v -> Navigation.findNavController(v).navigateUp());
        }

        // Bắt sự kiện nút Thanh toán & Hoàn tất
        if (btnThanhToanHoanTat != null) {
            btnThanhToanHoanTat.setOnClickListener(v -> {
                // Tạo chuỗi tóm tắt món ăn
                StringBuilder chiTietBuilder = new StringBuilder();
                for (int i = 0; i < list.size(); i++) {
                    ThucDonItem item = list.get(i);
                    if (item.getMonAn() != null) {
                        chiTietBuilder.append(item.getMonAn().getTenmon())
                                .append(" (x").append(item.getSoLuong()).append(")");
                        if (i < list.size() - 1) {
                            chiTietBuilder.append(", ");
                        }
                    }
                }

                // Lưu vào CSDL SQLite
                HoaDon hoaDon = new HoaDon(0, maHD, ngayGioNow, tongSoLuong, tongTien, chiTietBuilder.toString());
                hoaDonDao.insert(hoaDon);

                Toast.makeText(getContext(), "Đã thanh toán và lưu hóa đơn " + maHD + " thành công!", Toast.LENGTH_LONG).show();

                // Làm sạch thực đơn
                ThucDonManager.getInstance().clear();

                // Chuyển tới trang Thống kê để xem ngay Lịch sử hóa đơn
                Navigation.findNavController(v).navigate(R.id.fragmentThongKe);
            });
        }

        return view;
    }
}
