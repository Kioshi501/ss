package com.example.ss;

import android.os.Bundle;
import java.util.List;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.view.ViewGroup;
import android.view.LayoutInflater;
import androidx.recyclerview.widget.RecyclerView;
import androidx.annotation.NonNull;
import android.content.Intent;
import android.content.Context;

public class SimpleAdapter2 extends RecyclerView.Adapter<SimpleAdapter2.ViewHolder> {


    private List<String> names1;
    private List<String> names11;
    private List<Integer> images1;
    private List<Integer> images2;

    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    private OnItemClickListener listener;

    // Конструктор должен быть ТОЧНО таким
    public SimpleAdapter2(List<String> names1, List<String> names11,
                         List<Integer> images1, List<Integer> images2) {
        this.names1 = names1;
        this.names11 = names11;
        this.images1 = images1;
        this.images2 = images2;
    }
    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_simple22, parent, false);
        return new ViewHolder(view);
    }



    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.tvLocation.setText(names1.get(position));
        holder.tvLikesCount.setText(names11.get(position));
        holder.ivPostImage.setImageResource(images1.get(position));
        holder.ivLike.setImageResource(images2.get(position));


        // Обработчик клика на картинку
        holder.ivPostImage.setOnClickListener(v -> {
            // Получаем актуальную позицию
            int adapterPosition = holder.getAdapterPosition();

            // Проверяем что позиция валидна и это первый пост
            if (adapterPosition != RecyclerView.NO_POSITION && adapterPosition == 0) {
                Context context = v.getContext();
                Intent intent = new Intent(context, News.class);

                // Используем adapterPosition для получения данных
                intent.putExtra("LOCATION_NAME", names1.get(adapterPosition));
                intent.putExtra("LIKES_COUNT", names11.get(adapterPosition));
                intent.putExtra("IMAGE_RESOURCE", images1.get(adapterPosition));

                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return names1.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPostImage;
        TextView tvLocation;
        ImageView ivLike;
        TextView tvLikesCount;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPostImage = itemView.findViewById(R.id.ivPostImage);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            ivLike = itemView.findViewById(R.id.ivLike);
            tvLikesCount = itemView.findViewById(R.id.tvLikesCount);
        }
    }
}