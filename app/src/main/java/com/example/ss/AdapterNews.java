package com.example.ss;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.List;


public class AdapterNews extends RecyclerView.Adapter<AdapterNews.ViewHolder> {
    private List<Integer> images;
    private List<String> names;
    public AdapterNews(List<Integer> images, List<String> names) {
        this.images = images;
        this.names = names;
    }

    @Override
    public AdapterNews.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_news, parent, false);
        return new AdapterNews.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AdapterNews.ViewHolder holder, int position) {
        holder.imageView.setImageResource(images.get(position));
        holder.nameText.setText(names.get(position));

    }

    @Override
    public int getItemCount() {
        return names.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView nameText;
        public ViewHolder(View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.imageView12);
            nameText = itemView.findViewById(R.id.textView9);

        }
    }
}
