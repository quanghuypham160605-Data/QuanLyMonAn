package com.example.quanlymonan.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quanlymonan.Adapter.ThucDonAdapter;
import com.example.quanlymonan.R;
import com.example.quanlymonan.ThucDonItem;
import com.example.quanlymonan.ThucDonManager;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class FragmentThucDon extends Fragment {

    private RecyclerView rvThucDon;
    private TextView txtTongTien;
    private ThucDonAdapter adapter;
    private ArrayList<ThucDonItem> list;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_thuc_don, container, false);

        rvThucDon = view.findViewById(R.id.rvThucDon);
        txtTongTien = view.findViewById(R.id.txtTongTien);

        list = ThucDonManager.getInstance().getThucDonList();

        adapter = new ThucDonAdapter(list, new ThucDonAdapter.OnQuantityChangeListener() {
            @Override
            public void onIncrease(int position) {
                ThucDonManager.getInstance().tangSoLuong(position);
                adapter.notifyItemChanged(position);
                capNhatTongTien();
            }

            @Override
            public void onDecrease(int position) {
                ThucDonManager.getInstance().giamSoLuong(position);
                adapter.notifyDataSetChanged();
                capNhatTongTien();
            }

            @Override
            public void onRemove(int position) {
                ThucDonManager.getInstance().removeMonAn(position);
                adapter.notifyDataSetChanged();
                capNhatTongTien();
            }
        });

        rvThucDon.setLayoutManager(new LinearLayoutManager(getContext()));
        rvThucDon.setAdapter(adapter);

        capNhatTongTien();

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        capNhatTongTien();
    }

    private void capNhatTongTien() {
        if (txtTongTien != null) {
            int tongTien = ThucDonManager.getInstance().getTongTien();
            DecimalFormat formatter = new DecimalFormat("#,### đ");
            txtTongTien.setText(formatter.format(tongTien));
        }
    }
}