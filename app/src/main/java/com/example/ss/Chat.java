package com.example.ss;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.EditText;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Arrays;
import java.util.List;

public class Chat extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_chat);
        ImageView imageView1 = findViewById(R.id.imageView5);
        ImageView imageView3 = findViewById(R.id.imageView7);
        ImageView imageView2 = findViewById(R.id.imageView6);
        imageView1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Chat.this, MainActivity.class);
                startActivity(intent);
            }
        });
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Chat.this, Chat.class);
                startActivity(intent);
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Chat.this, Profile.class);
                startActivity(intent);
            }
        });


        List<Integer> images = Arrays.asList(
                R.drawable._106_20251016215310,
                R.drawable._106_20251016215310,
                R.drawable._106_20251016215310,
                R.drawable._106_20251016215310,
                R.drawable._106_20251016215310

        );

        // Настраиваем RecyclerView
        RecyclerView recyclerView = findViewById(R.id.recyclerView21);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        recyclerView.setLayoutManager(layoutManager);

        AdapterChat adapter = new AdapterChat(images);
        recyclerView.setAdapter(adapter);



    }
}