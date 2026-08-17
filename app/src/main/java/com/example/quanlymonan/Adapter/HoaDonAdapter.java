package com.example.quanlymonan.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quanlymonan.R;
import com.example.quanlymonan.ThucDonItem;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class HoaDonAdapter extends RecyclerView.Adapter<HoaDonAdapter.ViewHolder> {

    private final ArrayList<ThucDonItem> list;

    public HoaDonAdapter(ArrayList<ThucDonItem> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_hoa_don, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ThucDonItem item = list.get(position);

        DecimalFormat formatter = new DecimalFormat("#,### đ");

        if (item.getMonAn() != null) {
            holder.txtTenMonHoaDon.setText(item.getMonAn().getTenmon());
            String chiTiet = item.getSoLuong() + " x " + formatter.format(item.getMonAn().getGia());
            holder.txtChiTietHoaDon.setText(chiTiet);
        }

        holder.txtThanhTienHoaDon.setText(formatter.format(item.getThanhTien()));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTenMonHoaDon, txtChiTietHoaDon, txtThanhTienHoaDon;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTenMonHoaDon = itemView.findViewById(R.id.txtTenMonHoaDon);
            txtChiTietHoaDon = itemView.findViewById(R.id.txtChiTietHoaDon);
            txtThanhTienHoaDon = itemView.findViewById(R.id.txtThanhTienHoaDon);
        }
    }
}
