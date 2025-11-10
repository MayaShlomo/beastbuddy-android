package com.example.beastbuddy.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.beastbuddy.R;
import com.example.beastbuddy.models.Animal;


import java.util.List;

public class AnimalAdapter extends RecyclerView.Adapter<AnimalAdapter.AnimalViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(Animal animal);
    }

    private List<Animal> animals;
    private OnItemClickListener listener;

    public AnimalAdapter(List<Animal> animals, OnItemClickListener listener) {
        this.animals = animals;
        this.listener = listener;
    }

    @NonNull
    @Override
    public AnimalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_animal, parent, false);
        return new AnimalViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AnimalViewHolder holder, int position) {
        Animal animal = animals.get(position);
        holder.bind(animal, listener);
    }

    @Override
    public int getItemCount() {
        return animals.size();
    }

    public static class AnimalViewHolder extends RecyclerView.ViewHolder {
        TextView tvName;
        ImageView ivAnimal;

        public AnimalViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvAnimalName);
            ivAnimal = itemView.findViewById(R.id.ivAnimalImage);
        }

        public void bind(Animal animal, OnItemClickListener listener) {
            tvName.setText(animal.getName());


            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onItemClick(animal);
                }
            });
        }
    }
}
