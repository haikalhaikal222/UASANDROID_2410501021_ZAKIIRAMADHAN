package com.example.utsandroid_2410501021_zakiiramadhan;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TumbuhanFragment extends Fragment {
    private EndemikAdapter adapter;
    private List<EndemikEntity> listDataAsli = new ArrayList<>(); // Penyimpan data mentah

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tumbuhan, container, false);

        RecyclerView rv = view.findViewById(R.id.recyclerView);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new EndemikAdapter();
        rv.setAdapter(adapter);

        EditText etSearch = view.findViewById(R.id.etSearch);
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterData(s.toString()); // Panggil fungsi filter tiap kali huruf diketik
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        loadDataTumbuhan();
        return view;
    }

    private void loadDataTumbuhan() {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.execute(() -> {
            listDataAsli = AppDatabase.getDatabase(requireContext()).endemikDao().getTumbuhan();
            requireActivity().runOnUiThread(() -> {
                // Tampilkan semua data saat pertama kali buka
                adapter.setData(listDataAsli, requireContext());
            });
        });
    }

    // FITUR PENCARIAN (Search)
    private void filterData(String keyword) {
        List<EndemikEntity> dataSaringan = new ArrayList<>();
        for (EndemikEntity item : listDataAsli) {
            // Cek apakah nama mengandung huruf yang diketik (Abaikan huruf besar/kecil)
            if (item.nama.toLowerCase().contains(keyword.toLowerCase())) {
                dataSaringan.add(item);
            }
        }
        adapter.setData(dataSaringan, requireContext()); // Update list dengan hasil saringan
    }
}