package com.example.androidversions;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class VersionAdapter extends RecyclerView.Adapter<VersionAdapter.ViewHolder> {

    private final List<AndroidVersion> items;

    VersionAdapter(List<AndroidVersion> items) {
        this.items = items;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final ImageView logo;
        final TextView codeName, version;

        ViewHolder(View view) {
            super(view);
            logo = view.findViewById(R.id.logoImage);
            codeName = view.findViewById(R.id.codeNameText);
            version = view.findViewById(R.id.versionText);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_version, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AndroidVersion item = items.get(position);
        holder.logo.setImageResource(item.imageResId);
        holder.codeName.setText(item.codeName);
        holder.version.setText(item.version);

        // Alternate row colors
        int color = position % 2 == 0 ? R.color.row_even : R.color.row_odd;
        MaterialCardView card = (MaterialCardView) holder.itemView;
        card.setCardBackgroundColor(ContextCompat.getColor(card.getContext(), color));

        holder.itemView.setOnClickListener(v -> Toast.makeText(
                v.getContext(),
                "You selected: " + item.codeName + " (" + item.version + ")",
                Toast.LENGTH_SHORT).show());
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}