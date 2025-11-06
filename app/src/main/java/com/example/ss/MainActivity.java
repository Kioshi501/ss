package com.example.ss;

import android.os.Bundle;
import android.content.Intent;

import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        List<String> names1 = Arrays.asList("Медуза", "Цветы", "Атмосфера", "Пляж", "Горы");
        List<String> names11 = Arrays.asList("152", "78", "297", "93", "121");
        List<Integer> images1 = Arrays.asList(
                R.drawable.rounded_in_photoretrica111,
                R.drawable.vodopad2,
                R.drawable.rounded_in_photoretrica111,
                R.drawable.vodopad2,
                R.drawable.rounded_in_photoretrica111
        );

        List<Integer> images2 = Arrays.asList(
                R.drawable.likemessage_81127_1,
                R.drawable.likemessage_81127_1,
                R.drawable.likemessage_81127_1,
                R.drawable.likemessage_81127_1,
                R.drawable.likemessage_81127_1
        );

        // Настраиваем RecyclerView
        RecyclerView recyclerView1 = findViewById(R.id.recyclerView2);
        LinearLayoutManager layoutManager1 = new LinearLayoutManager(
                this, LinearLayoutManager.VERTICAL, false);
        recyclerView1.setLayoutManager(layoutManager1);

        SimpleAdapter2 adapter1 = new SimpleAdapter2(names1, names11, images1, images2);
        recyclerView1.setAdapter(adapter1);


//getItemCount1


        List<String> names = Arrays.asList("Никнейм", "Никнейм", "Никнейм", "Никнейм", "Никнейм", "Никнейм", "Никнейм", "Никнейм", "Никнейм");
        List<Integer> images = Arrays.asList(
                R.drawable.untitled1212,
                R.drawable.untitled_1,
                R.drawable.untitled_2,
                R.drawable.untitled_3,
                R.drawable.untitled_4,
                R.drawable.untitled1212,
                R.drawable.untitled_1,
                R.drawable.untitled_2,
                R.drawable.untitled_3,
                R.drawable.untitled_4,
                R.drawable.untitled1212,
                R.drawable.untitled_1

        );

        // Настраиваем RecyclerView
        RecyclerView recyclerView = findViewById(R.id.recyclerView1);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        recyclerView.setLayoutManager(layoutManager);

        SimpleAdapter adapter = new SimpleAdapter(names, images);
        recyclerView.setAdapter(adapter);






        ImageView imageView1 = findViewById(R.id.imageView5);
        ImageView imageView3 = findViewById(R.id.imageView7);
        ImageView imageView2 = findViewById(R.id.imageView6);
        imageView1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, Chat.class);
                startActivity(intent);
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, Profile.class);
                startActivity(intent);
            }
        });
    }


}



