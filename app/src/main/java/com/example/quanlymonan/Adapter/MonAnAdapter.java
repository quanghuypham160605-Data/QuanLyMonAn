package com.example.quanlymonan.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.quanlymonan.MonAn;
import com.example.quanlymonan.R;
import com.example.quanlymonan.ThucDonManager;

import java.util.ArrayList;

public class MonAnAdapter extends RecyclerView.Adapter<MonAnAdapter.ViewHolder> {

    private ArrayList<MonAn> list;
    private ItemClick itemClick;

    public interface ItemClick {
        void onClick(MonAn monAn, View view);
    }

    public MonAnAdapter(ArrayList<MonAn> list, ItemClick itemClick) {
        this.list = list;
        this.itemClick = itemClick;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_monan, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MonAn monAn = list.get(position);

        holder.txtTenMon.setText(monAn.getTenmon());
        String loai = monAn.getLoaimon();
        if (holder.txtLoaiMon != null) {
            holder.txtLoaiMon.setText(loai != null && !loai.isEmpty() ? loai : "Món ăn");
        }
        
        java.text.DecimalFormat formatter = new java.text.DecimalFormat("#,### đ");
        holder.txtGia.setText(formatter.format(monAn.getGia()));

        // Chọn hình ảnh đại diện mặc định theo danh mục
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

        // Tải ảnh trực tuyến từ URL bằng Glide
        if (holder.imgMon != null) {
            String url = monAn.getHinhAnh();
            if (url != null && !url.trim().isEmpty()) {
                Glide.with(holder.itemView.getContext())
                        .load(url)
                        .placeholder(defaultImage)
                        .error(defaultImage)
                        .into(holder.imgMon);
            } else {
                holder.imgMon.setImageResource(defaultImage);
            }
        }

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                itemClick.onClick(monAn, holder.txtTenMon);
            }
        });

        if (holder.btnThem != null) {
            holder.btnThem.setOnClickListener(v -> {
                ThucDonManager.getInstance().addMonAn(monAn);
                Toast.makeText(v.getContext(), "Đã thêm " + monAn.getTenmon() + " vào Thực đơn", Toast.LENGTH_SHORT).show();
            });
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgMon;
        TextView txtTenMon, txtLoaiMon, txtGia;
        ImageButton btnThem;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgMon = itemView.findViewById(R.id.imgMon);
            txtTenMon = itemView.findViewById(R.id.txtTenMon);
            txtLoaiMon = itemView.findViewById(R.id.txtLoaiMon);
            txtGia = itemView.findViewById(R.id.txtGia);
            btnThem = itemView.findViewById(R.id.btnthem);
        }
    }
}