package com.nexus.assignment1onboardingscreens;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.Toast;

import com.nexus.assignment1onboardingscreens.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity implements Fragment2.OnDataPass, Fragment3.OnCheckboxStateChanged {

    private ActivityMainBinding binding;
    private int currentFragment = 1;
    private String userName = "";

    private Fragment1 fragment1;
    private Fragment2 fragment2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        fragment1 = Fragment1.newInstance(null, null);
        fragment2 = new Fragment2();

        getSupportFragmentManager()
                .beginTransaction()
                .add(R.id.fragment_container, fragment1)
                .commit();

        binding.buttonContinue.setOnClickListener(view -> {
            if (currentFragment == 1) {
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, fragment2)
                        .addToBackStack(null)
                        .commit();
                currentFragment = 2;

            } else if (currentFragment == 2) {
                if (fragment2.validateAndSendData()) {
                    currentFragment = 3;
                } else {
                    Toast.makeText(this, "Enter name!", Toast.LENGTH_SHORT).show();
                }

            } else if (currentFragment == 3) {
                Toast.makeText(this, "Onboarding Completed! Welcome " + userName, Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    public void onDataPassed(String name) {
        this.userName = name;

        Fragment3 fragment3 = Fragment3.newInstance(userName);
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment3)
                .addToBackStack(null)
                .commit();

        binding.buttonContinue.setEnabled(false);
    }

    @Override
    public void onStateChanged(boolean isChecked) {
        if (isChecked) {
            binding.buttonContinue.setEnabled(true);
            binding.buttonContinue.setText("Finish");
        } else {
            binding.buttonContinue.setEnabled(false);
            binding.buttonContinue.setText("Continue");
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        if (currentFragment > 1) {
            currentFragment--;
            binding.buttonContinue.setEnabled(true);
            binding.buttonContinue.setText("Continue");
        }
    }
}