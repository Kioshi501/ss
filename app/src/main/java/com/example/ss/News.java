package com.example.ss;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Arrays;
import java.util.List;

public class News extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_news);
        TextView text = findViewById(R.id.textView10);
        text.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(News.this, MainActivity.class);
                startActivity(intent);
            }
        });

        List<Integer> images = Arrays.asList(
                R.drawable.rectangle_19

        );
        List<String> names = Arrays.asList("Подробный текст поста\n" +
                "Подробный текст поста\n" +
                "Подробный текст поста\n" +
                "Подробный текст поста\n" +
                "Подробный текст поста\n" +
                "Подробный текст поста");

        // Настраиваем RecyclerView
        RecyclerView recyclerView = findViewById(R.id.recyclerView2);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        recyclerView.setLayoutManager(layoutManager);

        AdapterNews adapter = new AdapterNews(images, names);
        recyclerView.setAdapter(adapter);
    }
}