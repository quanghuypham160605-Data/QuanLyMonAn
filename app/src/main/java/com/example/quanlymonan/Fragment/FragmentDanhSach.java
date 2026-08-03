package com.example.quanlymonan.Fragment;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.app.Dialog;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.PopupMenu;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.quanlymonan.Adapter.MonAnAdapter;
import com.example.quanlymonan.MonAn;
import com.example.quanlymonan.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quanlymonan.Dao.MonAnDao;

import java.util.ArrayList;

public class FragmentDanhSach extends Fragment {
    FloatingActionButton btnthem;
    MonAnDao dao;

    RecyclerView rvMonAn;
    TextView txtEmpty;
    EditText edtTimKiem;
    TabLayout tabLoaiMon;

    ArrayList<MonAn> list;
    MonAnAdapter adapter;

    private String currentLoaiMon = "Tất cả";
    private final String[] danhMucMon = {"Món chính", "Món nước", "Đồ uống", "Khác"};

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_danh_sach, container, false);

        rvMonAn = view.findViewById(R.id.rvMonAn);
        txtEmpty = view.findViewById(R.id.txtEmpty);
        btnthem = view.findViewById(R.id.btnthem);
        tabLoaiMon = view.findViewById(R.id.tabLoaiMon);
        edtTimKiem = view.findViewById(R.id.edtTimKiem);

        dao = new MonAnDao(getContext());
        list = new ArrayList<>();

        adapter = new MonAnAdapter(list, (monAn, view1) -> {

            PopupMenu popupMenu = new PopupMenu(getContext(), view1);
            popupMenu.inflate(R.menu.popup_menu);

            popupMenu.setOnMenuItemClickListener(item -> {

                if (item.getItemId() == R.id.mnu_update) {
                    DialogSua(monAn);
                    return true;
                }

                if (item.getItemId() == R.id.mnu_delete) {
                    dao.delete(monAn.getId());
                    loadData();
                    Toast.makeText(getContext(), "Đã xóa", Toast.LENGTH_SHORT).show();
                    return true;
                }

                return false;
            });

            popupMenu.show();
        });

        rvMonAn.setLayoutManager(new LinearLayoutManager(getContext()));
        rvMonAn.setAdapter(adapter);

        // Lắng nghe sự kiện chọn Tab Danh Mục (Món chính, Món nước, Đồ uống, Khác)
        if (tabLoaiMon != null) {
            tabLoaiMon.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
                @Override
                public void onTabSelected(TabLayout.Tab tab) {
                    if (tab != null && tab.getText() != null) {
                        currentLoaiMon = tab.getText().toString();
                        loadData();
                    }
                }

                @Override
                public void onTabUnselected(TabLayout.Tab tab) {}

                @Override
                public void onTabReselected(TabLayout.Tab tab) {}
            });
        }

        // Lắng nghe ô tìm kiếm
        if (edtTimKiem != null) {
            edtTimKiem.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    loadData();
                }

                @Override
                public void afterTextChanged(Editable s) {}
            });
        }

        // Tải dữ liệu ban đầu
        loadData();

        // Bắt sự kiện bấm nút Thêm
        if (btnthem != null) {
            btnthem.setOnClickListener(v -> DialogThem());
        }

        return view;
    }

    private void loadData() {
        String keyword = edtTimKiem != null ? edtTimKiem.getText().toString().trim() : "";
        list.clear();

        if (keyword.isEmpty()) {
            list.addAll(dao.getByLoai(currentLoaiMon));
        } else {
            list.addAll(dao.searchByTenAndLoai(keyword, currentLoaiMon));
        }

        adapter.notifyDataSetChanged();

        if (txtEmpty != null) {
            txtEmpty.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
        }
    }

    private void DialogThem() {
        Dialog dialog = new Dialog(getContext());
        dialog.setContentView(R.layout.dialog_themmon);

        EditText edtTenMon = dialog.findViewById(R.id.edtTenMon);
        EditText edtGia = dialog.findViewById(R.id.edtGia);
        Spinner spnLoaiMon = dialog.findViewById(R.id.spnLoaiMon);
        EditText edtHinhAnh = dialog.findViewById(R.id.edtHinhAnh);
        Button btnLuu = dialog.findViewById(R.id.btnLuu);

        if (spnLoaiMon != null) {
            ArrayAdapter<String> adapterSpinner = new ArrayAdapter<>(
                    getContext(),
                    android.R.layout.simple_spinner_item,
                    danhMucMon
            );
            adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spnLoaiMon.setAdapter(adapterSpinner);

            // Mặc định chọn theo Tab đang mở
            for (int i = 0; i < danhMucMon.length; i++) {
                if (danhMucMon[i].equalsIgnoreCase(currentLoaiMon)) {
                    spnLoaiMon.setSelection(i);
                    break;
                }
            }
        }

        btnLuu.setOnClickListener(v -> {
            String ten = edtTenMon.getText().toString().trim();
            String giaText = edtGia.getText().toString().trim();
            String loai = spnLoaiMon != null ? spnLoaiMon.getSelectedItem().toString() : "Khác";
            String hinh = edtHinhAnh != null ? edtHinhAnh.getText().toString().trim() : "";

            if (ten.isEmpty() || giaText.isEmpty()) {
                Toast.makeText(getContext(), "Vui lòng nhập đầy đủ tên và giá món", Toast.LENGTH_SHORT).show();
                return;
            }

            int gia;
            try {
                gia = Integer.parseInt(giaText);
            } catch (NumberFormatException e) {
                Toast.makeText(getContext(), "Giá tiền không hợp lệ", Toast.LENGTH_SHORT).show();
                return;
            }

            if (hinh.isEmpty()) {
                hinh = "https://images.unsplash.com/photo-1546069901-ba9599a7e63c?auto=format&fit=crop&w=400&q=80";
            }

            MonAn monAn = new MonAn(0, ten, gia, loai, "", hinh);
            dao.insert(monAn);

            loadData();
            Toast.makeText(getContext(), "Đã thêm món ăn thành công", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        });

        dialog.show();
    }

    private void DialogSua(MonAn monAn) {
        Dialog dialog = new Dialog(getContext());
        dialog.setContentView(R.layout.dialog_themmon);

        EditText edtTenMon = dialog.findViewById(R.id.edtTenMon);
        EditText edtGia = dialog.findViewById(R.id.edtGia);
        Spinner spnLoaiMon = dialog.findViewById(R.id.spnLoaiMon);
        EditText edtHinhAnh = dialog.findViewById(R.id.edtHinhAnh);
        Button btnLuu = dialog.findViewById(R.id.btnLuu);

        edtTenMon.setText(monAn.getTenmon());
        edtGia.setText(String.valueOf(monAn.getGia()));
        if (edtHinhAnh != null) {
            edtHinhAnh.setText(monAn.getHinhAnh());
        }

        if (spnLoaiMon != null) {
            ArrayAdapter<String> adapterSpinner = new ArrayAdapter<>(
                    getContext(),
                    android.R.layout.simple_spinner_item,
                    danhMucMon
            );
            adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spnLoaiMon.setAdapter(adapterSpinner);

            for (int i = 0; i < danhMucMon.length; i++) {
                if (danhMucMon[i].equalsIgnoreCase(monAn.getLoaimon())) {
                    spnLoaiMon.setSelection(i);
                    break;
                }
            }
        }

        btnLuu.setText("Cập nhật");

        btnLuu.setOnClickListener(v -> {
            String ten = edtTenMon.getText().toString().trim();
            String giaText = edtGia.getText().toString().trim();
            String loai = spnLoaiMon != null ? spnLoaiMon.getSelectedItem().toString() : monAn.getLoaimon();
            String hinh = edtHinhAnh != null ? edtHinhAnh.getText().toString().trim() : monAn.getHinhAnh();

            if (ten.isEmpty() || giaText.isEmpty()) {
                Toast.makeText(getContext(), "Vui lòng nhập đầy đủ tên và giá món", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                monAn.setTenmon(ten);
                monAn.setGia(Integer.parseInt(giaText));
                monAn.setLoaimon(loai);
                monAn.setHinhAnh(hinh);
                monAn.setMota("");

                dao.update(monAn);
                loadData();
                Toast.makeText(getContext(), "Đã cập nhật món ăn", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            } catch (NumberFormatException e) {
                Toast.makeText(getContext(), "Giá tiền không hợp lệ", Toast.LENGTH_SHORT).show();
            }
        });

        dialog.show();
    }
}