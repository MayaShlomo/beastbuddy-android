package com.example.beastbuddy.fragments;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.example.beastbuddy.R;

public class HomePage extends Fragment {

    public HomePage() {
        // Required empty public constructor
    }

    public static HomePage newInstance() {
        return new HomePage();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home_page, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // כפתור "סייר בחיות"
        Button btnBrowseAnimals = view.findViewById(R.id.btnBrowseAnimals);
        btnBrowseAnimals.setOnClickListener(v -> {
            // ניווט לרשימת החיות – ודאי שב-nav_graph.xml מוגדר action מתאים
            NavController navController = Navigation.findNavController(view);
            navController.navigate(R.id.action_homePage_to_animalListFragment);
        });
    }
}
