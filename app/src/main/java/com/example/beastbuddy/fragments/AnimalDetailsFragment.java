package com.example.beastbuddy.fragments;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.beastbuddy.R;
import com.example.beastbuddy.adapters.CommentAdapter;
import com.example.beastbuddy.models.Comment;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.*;

import java.util.ArrayList;
import java.util.List;

public class AnimalDetailsFragment extends Fragment {

    private TextView tvName, tvDescription;
    private RecyclerView rvComments;
    private CommentAdapter commentAdapter;
    private List<Comment> commentList;

    private EditText etNewComment;
    private Button btnSendComment;

    private DatabaseReference animalRef, commentsRef;

    private String animalId;
    private String animalName;
    private String animalDescription;
    private String animalImageUrl; // אם תרצי להציג תמונה

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {


        return inflater.inflate(R.layout.fragment_animal_details, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        NavController navController = Navigation.findNavController(view);
        tvName = view.findViewById(R.id.tvAnimalDetailName);
        tvDescription = view.findViewById(R.id.tvAnimalDetailDescription);
        rvComments = view.findViewById(R.id.rvComments);
        etNewComment = view.findViewById(R.id.etNewComment);
        btnSendComment = view.findViewById(R.id.btnSendComment);


        // מקבלים את הערכים שהעברנו ב-Bundle
        if (getArguments() != null) {
            animalId = getArguments().getString("animalId");
            animalName = getArguments().getString("animalName");
            animalDescription = getArguments().getString("animalDescription");
            animalImageUrl = getArguments().getString("animalImageUrl"); // אופציונלי
        }

        tvName.setText(animalName);
        tvDescription.setText(animalDescription);

        // הכנה של Realtime Database
        animalRef = FirebaseDatabase.getInstance().getReference("animals").child(animalId);
        commentsRef = animalRef.child("comments");

        // הגדרת רשימת התגובות וה-Adapter
        commentList = new ArrayList<>();
        commentAdapter = new CommentAdapter(commentList);
        rvComments.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvComments.setAdapter(commentAdapter);

        // טוען תגובות מה-Firebase
        loadCommentsFromFirebase();

        // כפתור לשליחת תגובה חדשה
        btnSendComment.setOnClickListener(v -> {
            postNewComment();
        });
    }

    private void loadCommentsFromFirebase() {
        commentsRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                commentList.clear();
                for (DataSnapshot ds : snapshot.getChildren()) {
                    Comment comment = ds.getValue(Comment.class);
                    if (comment != null) {
                        commentList.add(comment);
                    }
                }
                commentAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(requireContext(), "Error loading comments", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void postNewComment() {
        String text = etNewComment.getText().toString().trim();
        if (TextUtils.isEmpty(text)) {
            Toast.makeText(requireContext(), "נא לכתוב תגובה", Toast.LENGTH_SHORT).show();
            return;
        }

        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser == null) {
            Toast.makeText(requireContext(), "User not logged in", Toast.LENGTH_SHORT).show();
            return;
        }

        String commentId = commentsRef.push().getKey();
        if (commentId == null) {
            return;
        }

        Comment comment = new Comment(
                commentId,
                currentUser.getUid(),
                currentUser.getEmail(),
                text,
                System.currentTimeMillis()
        );

        commentsRef.child(commentId).setValue(comment)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        etNewComment.setText("");
                        Toast.makeText(requireContext(), "תגובה נוספה בהצלחה", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(requireContext(), "שגיאה בהוספת התגובה", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
