package com.example.beastbuddy.fragments;
import androidx.fragment.app.Fragment;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.beastbuddy.R;
import com.example.beastbuddy.adapters.AnimalAdapter;
import com.example.beastbuddy.models.Animal;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

/**
 * פרגמנט המציג רשימת בעלי חיים (באמצעות RecyclerView).
 * מושך את המידע מ-Firebase Realtime Database בענף "animals".
 */
public class AnimalListFragment extends Fragment implements AnimalAdapter.OnItemClickListener {

    private RecyclerView recyclerView;
    private AnimalAdapter animalAdapter;
    private ArrayList<Animal> animalList;

    public AnimalListFragment() {
        // Required empty public constructor
    }

    // אפשר לוותר על ה-newInstance אם לא משתמשים בו בפועל
    public static AnimalListFragment newInstance() {
        return new AnimalListFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // משייך את הלייאאוט של הפרגמנט (ודא/י שיש לך את fragment_animal_list.xml או החלף בהתאם)
        return inflater.inflate(R.layout.fragment_animal_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.rvAnimals);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        animalList = new ArrayList<>();
        animalAdapter = new AnimalAdapter(animalList, this); // this = implements OnItemClickListener
        recyclerView.setAdapter(animalAdapter);

        loadAnimalsFromFirebase();
    }

    /**
     * טוען את רשימת החיות מ-Firebase Realtime Database, תחת הענף "animals".
     */
    private void loadAnimalsFromFirebase() {
        DatabaseReference animalsRef = FirebaseDatabase.getInstance().getReference("animals");
        animalsRef.addListenerForSingleValueEvent(new com.google.firebase.database.ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                animalList.clear();
                for (DataSnapshot ds : snapshot.getChildren()) {
                    Animal animal = ds.getValue(Animal.class);
                    if (animal != null) {
                        // אפשר לאחסן את ה-id (המפתח) אם רוצים
                        animal.setId(ds.getKey());
                        animalList.add(animal);
                    }
                }
                animalAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                // טיפול בשגיאה
            }
        });
    }

    /**
     * יופעל כאשר לוחצים על פריט ברשימה (ממומש דרך AnimalAdapter).
     * כאן ניתן לנווט לפרגמנט אחר ולהעביר פרמטרים על בעל החיים שנבחר.
     */
    @Override
    public void onItemClick(Animal animal) {
        // דוגמה להעברת הפרמטרים ב-Bundle. ניתן כמובן להשתמש ב-SafeArgs.
        Bundle bundle = new Bundle();
        bundle.putString("animalId", animal.getId());
        bundle.putString("animalName", animal.getName());
        bundle.putString("animalDescription", animal.getDescription());
        bundle.putString("animalImageUrl", animal.getImageUrl());

        NavController navController = Navigation.findNavController(requireView());
        navController.navigate(R.id.action_animalListFragment_to_animalDetailsFragment, bundle);
    }
}
