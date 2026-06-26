package com.nexus.assignment1onboardingscreens;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.nexus.assignment1onboardingscreens.databinding.Fragment3Binding;

public class Fragment3 extends Fragment {

    private Fragment3Binding binding;
    private static final String ARG_NAME = "user_name";
    private OnCheckboxStateChanged listener;

    public interface OnCheckboxStateChanged {
        void onStateChanged(boolean isChecked);
    }

    public Fragment3() {
    }

    public static Fragment3 newInstance(String name) {
        Fragment3 fragment = new Fragment3();
        Bundle args = new Bundle();
        args.putString(ARG_NAME, name);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = Fragment3Binding.inflate(inflater, container, false);

        if (getActivity() instanceof OnCheckboxStateChanged) {
            listener = (OnCheckboxStateChanged) getActivity();
        }

        if (getArguments() != null) {
            String name = getArguments().getString(ARG_NAME);
            binding.textViewWelcome.setText("Welcome, " + name);
        }

        binding.checkBoxConfirm.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (listener != null) {
                listener.onStateChanged(isChecked);
            }
        });

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}