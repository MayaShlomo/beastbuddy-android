package com.example.beastbuddy.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.beastbuddy.R;
import com.example.beastbuddy.activities.MainActivity;

public class Register extends Fragment {

    private EditText etEmail, etPassword, etConfirmPassword;
    private Button btnRegister, btnBackToLogin;

    public Register() {
        // Required empty public constructor
    }

    public static Register newInstance() {
        return new Register();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_register, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        etEmail = view.findViewById(R.id.etEmail);
        etPassword = view.findViewById(R.id.etPassword);
        etConfirmPassword = view.findViewById(R.id.etConfirmPassword);
        btnRegister = view.findViewById(R.id.btnRegister);
        btnBackToLogin = view.findViewById(R.id.btnBackToLogin);

        btnRegister.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(getContext(), "נא למלא את כל השדות", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!password.equals(confirmPassword)) {
                Toast.makeText(getContext(), "הסיסמאות אינן תואמות", Toast.LENGTH_SHORT).show();
                return;
            }

            ((MainActivity) requireActivity()).registerWithEmailAndPassword(email, password);
        });

        btnBackToLogin.setOnClickListener(v -> {
            ((MainActivity) requireActivity()).navigateToFragment(R.id.action_register_to_login);
        });
    }
}
