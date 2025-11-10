
package com.example.beastbuddy.fragments;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.beastbuddy.R;
import com.example.beastbuddy.activities.MainActivity;

public class Login extends Fragment {

    private EditText etEmail, etPassword;
    private Button btnLogin, btnGoToRegister;

    public Login() {
        // Required empty public constructor
    }

    // אם צריך factory method:
    public static Login newInstance() {
        return new Login();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_login, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        etEmail = view.findViewById(R.id.etEmail);
        etPassword = view.findViewById(R.id.etPassword);
        btnLogin = view.findViewById(R.id.btnLogin);
        btnGoToRegister = view.findViewById(R.id.btnGoToRegister);

        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            // קריאה לפונקציה ב-MainActivity
            ((MainActivity) requireActivity()).signInWithEmailAndPassword(email, password);
        });

        btnGoToRegister.setOnClickListener(v -> {
            // מעבר לפרגמנט Register
            ((MainActivity) requireActivity()).navigateToFragment(R.id.action_login_to_register);
        });
    }
}
