package com.example.zadatak_1;

import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TimePicker;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class ZadaciFragment extends Fragment {
    private static List<Zadatak> lista = new ArrayList<>();
    private RecyclerView rv;
    private FloatingActionButton fab;

    private BroadcastReceiver receiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            int count = intent.getIntExtra("count", 0);
            if (count % 2 != 0) {
                fab.setBackgroundTintList(ColorStateList.valueOf(Color.RED));
                CheckColorService.isRed = true;
            } else {
                fab.setBackgroundTintList(ColorStateList.valueOf(Color.BLUE));
                CheckColorService.isRed = false;
            }
        }
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle b) {
        View v = inflater.inflate(R.layout.fragment_zadaci, container, false);
        rv = v.findViewById(R.id.recyclerView);
        fab = v.findViewById(R.id.fab);

        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        final ZadaciAdapter adapter = new ZadaciAdapter(lista);
        rv.setAdapter(adapter);

        fab.setOnClickListener(view -> showDialog(adapter));

        return v;
    }

    private void showDialog(ZadaciAdapter adapter) {
        AlertDialog dialog = new AlertDialog.Builder(getContext()).create();
        View v = getLayoutInflater().inflate(R.layout.dialog_zadatak, null);

        EditText et = v.findViewById(R.id.etNaziv);
        TimePicker tp = v.findViewById(R.id.timePicker);
        tp.setIs24HourView(true);

        v.findViewById(R.id.btnOdustani).setOnClickListener(view -> dialog.dismiss());

        v.findViewById(R.id.btnPotvrdi).setOnClickListener(view -> {
            String time = tp.getHour() + ":" + String.format("%02d", tp.getMinute());
            lista.add(new Zadatak(et.getText().toString(), time));
            adapter.notifyDataSetChanged();

            Intent intent = new Intent("com.example.zadatak_1.ZADATAK_ADDED");
            intent.setPackage(getContext().getPackageName());
            intent.putExtra("count", lista.size());
            getContext().sendBroadcast(intent);

            dialog.dismiss();
        });

        dialog.setView(v);
        dialog.show();
    }

    @Override
    public void onResume() {
        super.onResume();
        IntentFilter filter = new IntentFilter("com.example.zadatak_1.ZADATAK_ADDED");
        getContext().registerReceiver(receiver, filter, Context.RECEIVER_NOT_EXPORTED);
    }

    @Override
    public void onPause() {
        super.onPause();
        getContext().unregisterReceiver(receiver);
    }
}