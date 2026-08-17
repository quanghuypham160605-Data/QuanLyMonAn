package com.example.quanlymonan.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quanlymonan.HoaDon;
import com.example.quanlymonan.R;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class LichSuHoaDonAdapter extends RecyclerView.Adapter<LichSuHoaDonAdapter.ViewHolder> {

    private final ArrayList<HoaDon> list;

    public LichSuHoaDonAdapter(ArrayList<HoaDon> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_lich_su_hoa_don, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        HoaDon item = list.get(position);

        holder.txtLichSuMaHD.setText(item.getMaHoaDon());
        holder.txtLichSuNgayGio.setText(item.getNgayGio());
        holder.txtLichSuChiTiet.setText(item.getChiTiet() != null ? item.getChiTiet() : "Chi tiết thực đơn");
        holder.txtLichSuTongSL.setText("Tổng: " + item.getTongSoLuong() + " phần ăn");

        DecimalFormat formatter = new DecimalFormat("#,### đ");
        holder.txtLichSuTongTien.setText(formatter.format(item.getTongTien()));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtLichSuMaHD, txtLichSuNgayGio, txtLichSuChiTiet, txtLichSuTongSL, txtLichSuTongTien;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtLichSuMaHD = itemView.findViewById(R.id.txtLichSuMaHD);
            txtLichSuNgayGio = itemView.findViewById(R.id.txtLichSuNgayGio);
            txtLichSuChiTiet = itemView.findViewById(R.id.txtLichSuChiTiet);
            txtLichSuTongSL = itemView.findViewById(R.id.txtLichSuTongSL);
            txtLichSuTongTien = itemView.findViewById(R.id.txtLichSuTongTien);
        }
    }
}
