package com.example.zadatak_1;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

public class KorisniciFragment extends Fragment {
    public static View root;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle b) {
        root = inflater.inflate(android.R.layout.simple_list_item_1, container, false);
        if(CheckColorService.shouldYellow) root.setBackgroundColor(Color.YELLOW);
        return root;
    }
}