package com.example.quanlymonan.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.quanlymonan.R;
import com.example.quanlymonan.ThucDonItem;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class ThucDonAdapter extends RecyclerView.Adapter<ThucDonAdapter.ViewHolder> {

    private final ArrayList<ThucDonItem> list;
    private final OnQuantityChangeListener listener;

    public interface OnQuantityChangeListener {
        void onIncrease(int position);
        void onDecrease(int position);
        void onRemove(int position);
    }

    public ThucDonAdapter(ArrayList<ThucDonItem> list, OnQuantityChangeListener listener) {
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_thucdon, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ThucDonItem item = list.get(position);

        if (item.getMonAn() != null) {
            holder.txtTenMonThucDon.setText(item.getMonAn().getTenmon());
            String loai = item.getMonAn().getLoaimon();
            holder.txtLoaiMonThucDon.setText(loai != null && !loai.isEmpty() ? loai : "Món ăn");

            int defaultImage = R.drawable.img_mon_chinh;
            if (loai != null) {
                if (loai.equalsIgnoreCase("Món nước")) {
                    defaultImage = R.drawable.img_mon_nuoc;
                } else if (loai.equalsIgnoreCase("Đồ uống")) {
                    defaultImage = R.drawable.img_do_uong;
                } else if (loai.equalsIgnoreCase("Khác")) {
                    defaultImage = R.drawable.img_khac;
                }
            }

            if (holder.imgMonThucDon != null) {
                String url = item.getMonAn().getHinhAnh();
                if (url != null && !url.trim().isEmpty()) {
                    Glide.with(holder.itemView.getContext())
                            .load(url)
                            .placeholder(defaultImage)
                            .error(defaultImage)
                            .into(holder.imgMonThucDon);
                } else {
                    holder.imgMonThucDon.setImageResource(defaultImage);
                }
            }
        }

        holder.txtSoLuong.setText(String.valueOf(item.getSoLuong()));

        DecimalFormat formatter = new DecimalFormat("#,### đ");
        holder.txtGiaThucDon.setText(formatter.format(item.getThanhTien()));

        holder.btnTang.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION && listener != null) {
                listener.onIncrease(pos);
            }
        });

        holder.btnGiam.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION && listener != null) {
                listener.onDecrease(pos);
            }
        });

        holder.btnXoaThucDon.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION && listener != null) {
                listener.onRemove(pos);
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgMonThucDon;
        TextView txtTenMonThucDon, txtLoaiMonThucDon, txtGiaThucDon, txtSoLuong;
        Button btnGiam, btnTang;
        ImageButton btnXoaThucDon;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgMonThucDon = itemView.findViewById(R.id.imgMonThucDon);
            txtTenMonThucDon = itemView.findViewById(R.id.txtTenMonThucDon);
            txtLoaiMonThucDon = itemView.findViewById(R.id.txtLoaiMonThucDon);
            txtGiaThucDon = itemView.findViewById(R.id.txtGiaThucDon);
            txtSoLuong = itemView.findViewById(R.id.txtSoLuong);
            btnGiam = itemView.findViewById(R.id.btnGiam);
            btnTang = itemView.findViewById(R.id.btnTang);
            btnXoaThucDon = itemView.findViewById(R.id.btnXoaThucDon);
        }
    }
}
