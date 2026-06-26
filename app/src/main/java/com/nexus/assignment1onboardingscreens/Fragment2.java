package com.nexus.assignment1onboardingscreens;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.nexus.assignment1onboardingscreens.databinding.Fragment2Binding;

public class Fragment2 extends Fragment {

    private Fragment2Binding binding;
    private OnDataPass listener;

    public interface OnDataPass {
        void onDataPassed(String name);
    }

    public Fragment2() { }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = Fragment2Binding.inflate(inflater, container, false);

        if (getActivity() instanceof OnDataPass) {
            listener = (OnDataPass) getActivity();
        }

        return binding.getRoot();
    }

    public boolean validateAndSendData() {
        String name = binding.editText.getText().toString().trim();
        if (!TextUtils.isEmpty(name)) {
            if (listener != null) {
                listener.onDataPassed(name);
            }
            return true;
        }
        return false;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}